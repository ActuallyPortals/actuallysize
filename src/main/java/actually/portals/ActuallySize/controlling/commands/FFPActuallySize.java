package actually.portals.ActuallySize.controlling.commands;

import gunging.ootilities.GungingOotilitiesMod.commands.friendly.FriendlyFeedbackPalette;
import gunging.ootilities.GungingOotilitiesMod.ootilityception.OotilityNumbers;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.NotNull;

/**
 * An elegant palette that brings out refinement and
 * high-class appropriate to the high heights of giants
 *
 * @since 1.0.0
 * @author Actually Portals
 */
public class FFPActuallySize  extends FriendlyFeedbackPalette {

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public int getBodyFormat() { return OotilityNumbers.bitShiftRGB(211, 211, 211); }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public @NotNull String consoleBodyFormat() { return "§7"; }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public int getExampleFormat() { return OotilityNumbers.bitShiftRGB(161, 222, 126); }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override
    public @NotNull String consoleExampleFormat() { return "§e"; }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public int getInputFormat() { return OotilityNumbers.bitShiftRGB(206, 169, 245); }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public @NotNull String consoleInputFormat() { return "§f"; }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public int getResultFormat() { return OotilityNumbers.bitShiftRGB(107, 194, 117); }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public @NotNull String consoleResultFormat() { return "§d"; }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public int getSuccessFormat() { return OotilityNumbers.bitShiftRGB(211, 242, 145); }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public @NotNull String consoleSuccessFormat() { return "§a"; }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public int getFailureFormat() { return OotilityNumbers.bitShiftRGB(222, 80, 146); }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public @NotNull String consoleFailureFormat() { return "§c"; }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public @NotNull MutableComponent getRawPrefix() {
        return Component.empty()
                .append(OotilityNumbers.applyStyle(Component.literal(" ⟦"), OotilityNumbers.bitShiftFormat(155, 97, 212, false, true, false, false)))
                .append(OotilityNumbers.applyStyle(Component.literal("⸢"), OotilityNumbers.bitShiftFormat(236, 217, 255, false, true, false, false)))
                .append(OotilityNumbers.applyStyle(Component.literal("⸥ "), OotilityNumbers.bitShiftFormat(193, 130, 255, false, true, false, false)))
                .append(OotilityNumbers.applyStyle(Component.literal("A"), OotilityNumbers.bitShiftFormat(100, 156, 106, false, true, false, false)))
                .append(OotilityNumbers.applyStyle(Component.literal("S"), OotilityNumbers.bitShiftFormat(158, 232, 166, false, true, false, false)))
                .append(OotilityNumbers.applyStyle(Component.literal("I"), OotilityNumbers.bitShiftFormat(115, 209, 125, false, true, false, false)))
                .append(Component.literal("#s"))
                .append(OotilityNumbers.applyStyle(Component.literal(" ⸤"), OotilityNumbers.bitShiftFormat(186, 151, 219, false, true, false, false)))
                .append(OotilityNumbers.applyStyle(Component.literal("⸣"), OotilityNumbers.bitShiftFormat(236, 217, 255, false, true, false, false)))
                .append(OotilityNumbers.applyStyle(Component.literal("⟧ "), OotilityNumbers.bitShiftFormat(193, 130, 255, false, true, false, false)));
    }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public @NotNull String getRawPrefixConsole() { return "§5[§aASI#s§5] "; }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public int getSubdivisionFormat() { return OotilityNumbers.bitShiftFormat(218, 204, 232, true, false, false ,false); }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public @NotNull String consoleSubdivisionFormat() { return "§7§o"; }
}
