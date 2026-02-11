package team.cagayakegirls.forgematica.printer;

import me.aleksilassila.litematica.printer.LitematicaMixinMod;
import me.aleksilassila.litematica.printer.PrinterReference;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

@Mod(value = PrinterReference.ID, dist = Dist.CLIENT)
public class ForgematicaPrinter {
    public ForgematicaPrinter() {
        new LitematicaMixinMod().onInitialize();
    }
}
