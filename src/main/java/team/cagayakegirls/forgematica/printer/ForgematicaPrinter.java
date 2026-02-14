package team.cagayakegirls.forgematica.printer;

import me.aleksilassila.litematica.printer.LitematicaMixinMod;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = ForgematicaPrinter.MOD_ID, dist = Dist.CLIENT)
public class ForgematicaPrinter {
    public static final String MOD_ID = "forgematica_printer";

    public ForgematicaPrinter() {
        new LitematicaMixinMod().onInitialize();
    }
}
