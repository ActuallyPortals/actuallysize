package actually.portals.ActuallySize.controlling.commands.preferences;

import gunging.ootilities.GungingOotilitiesMod.commands.core.building.GCMBranchNode;
import gunging.ootilities.GungingOotilitiesMod.commands.forge.GCCCommandRegistry;
import gunging.ootilities.GungingOotilitiesMod.commands.friendly.FriendlyFeedbackCategory;
import gunging.ootilities.GungingOotilitiesMod.ootilityception.OotilityNumbers;

/**
 * The branching root of preferences-related commands
 *
 * @since 1.0.0
 * @author Actually Portals
 */
public class ASCPreferencesNode extends GCMBranchNode {

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    public ASCPreferencesNode() {
        super("prefs");

        // Build tree
        addNode(new ASCCheckPrefs());

        // Build /help
        getHelp().activatePrefix(true, "Prefs");
        getHelp().log(FriendlyFeedbackCategory.INFORMATION, "$rPersonal preferences of every player. ");
        getHelp().activatePrefix(false, "Prefs");
        for (String helpLine : OotilityNumbers.chop("Every player is different and may configure the mod experience to their own taste, including you. ", GCCCommandRegistry.HELP_PARAGRAPH_WIDTH, "$b")) {
            getHelp().log(FriendlyFeedbackCategory.INFORMATION, helpLine);
        }
    }
}
