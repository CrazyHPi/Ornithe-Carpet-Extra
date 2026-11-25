package carpetextra.mixins.rules.commandBlockOutputToConsole;

import carpetextra.CarpetExtraSettings;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.handler.CommandManager;
import net.minecraft.server.command.source.CommandExecutor;
import net.minecraft.server.command.source.CommandSource;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CommandManager.class)
public abstract class CommandManagerMixin {
    @WrapWithCondition(
            method = "sendSuccess",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/MinecraftServer;sendMessage(Lnet/minecraft/text/Text;)V"
            )
    )
    private boolean shouldSendToConsole(MinecraftServer instance, Text message, @Local(argsOnly = true) CommandSource source) {
        return CarpetExtraSettings.commandBlockOutputToConsole || !(source instanceof CommandExecutor);
    }
}
