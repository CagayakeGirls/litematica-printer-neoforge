package me.aleksilassila.litematica.printer;

import me.aleksilassila.litematica.printer.config.Configs;
import me.aleksilassila.litematica.printer.config.Hotkeys;
import fi.dy.masa.malilib.hotkeys.KeyCallbackToggleBooleanConfigWithMessage;

public class LitematicaMixinMod
{
        public static Printer printer;

        public void onInitialize()
        {
                Hotkeys.TOGGLE_PRINTING_MODE.getKeybind()
                                .setCallback(new KeyCallbackToggleBooleanConfigWithMessage(Configs.PRINT_MODE));

                Printer.logger.info("{} initialized.", PrinterReference.MOD_STRING);
        }
}
