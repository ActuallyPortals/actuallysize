package actually.portals.ActuallySize.controlling.commands.preferences;

import gunging.ootilities.GungingOotilitiesMod.commands.core.building.GCMGooMCommandNode;
import gunging.ootilities.GungingOotilitiesMod.commands.core.parsing.GCPCommandStack;
import gunging.ootilities.GungingOotilitiesMod.commands.forge.argument.GCMPlayerArgument;
import gunging.ootilities.GungingOotilitiesMod.commands.friendly.FriendlyFeedbackProvider;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * The command to print all the configured preferences of a player
 *
 * @since 1.0.0
 * @author Actually Portals
 */
public class ASCCheckPrefs extends GCMGooMCommandNode {

    /**
     * An argument for this commend
     *
     * @since 1.0.0
     */
    @NotNull GCMPlayerArgument playerArg = new GCMPlayerArgument("player", "The player whose preferences to check. ");

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override public @NotNull String getCommandSubdivision() { return "Prefs Check"; }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    public ASCCheckPrefs() {
        super("check", "Check Preferences", "Prints out the preferences configured by a player. ");

        // Build arguments (in order)
        addArgument(playerArg);

        // Build /help
        buildHelp("$rCheck the preferences of a player. ", "Everyone has different tastes when it comes to enjoying this mod, use this command to confirm what interactions others want or don't want. ");
    }

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @Override @Nullable
    public String execute(@NotNull GCPCommandStack stack, @Nullable FriendlyFeedbackProvider ffp) {

        // Read the arguments (in order)
        ServerPlayer player = playerArg.supplied(stack, stack.getOptions().getSenderPlayer(), ffp);

        // Cancel in the case of a failure
        if (stack.isFailure()) { return null; }

        FriendlyFeedbackProvider.logSuccess(ffp, "$bBODY $eEXAMPLE $uUSER $rRESULT $sSUCCESS $fFAILURE", player.getScoreboardName());
        return "";
    }
}