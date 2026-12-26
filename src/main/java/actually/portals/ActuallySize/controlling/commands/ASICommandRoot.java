package actually.portals.ActuallySize.controlling.commands;

import actually.portals.ActuallySize.ActuallySizeInteractions;
import actually.portals.ActuallySize.controlling.commands.preferences.ASCPreferencesNode;
import gunging.ootilities.GungingOotilitiesMod.commands.core.building.GCMRootNode;
import gunging.ootilities.GungingOotilitiesMod.commands.forge.GCCCommandRegistry;
import gunging.ootilities.GungingOotilitiesMod.commands.forge.GCCGooMRegisterCommandsEvent;
import gunging.ootilities.GungingOotilitiesMod.commands.friendly.FriendlyFeedbackCategory;
import gunging.ootilities.GungingOotilitiesMod.ootilityception.OotilityNumbers;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;

/**
 * This is the host for the Actually Size commands root
 *
 * @since 1.0.0
 * @author Actually Portals
 */
@Mod.EventBusSubscriber(modid = ActuallySizeInteractions.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ASICommandRoot {

    /**
     * The root node for GooM
     *
     * @since 1.0.0
     */
    @NotNull final GCMRootNode asiRoot = new GCMRootNode("asi", new FFPActuallySize());

    /**
     * @since 1.0.0
     * @author Actually Portals
     */
    @NotNull public GCMRootNode getRoot() { return asiRoot; }

    /**
     * Registers the commands included with ASI
     *
     * @param event Event ran when commands are registered to GooM
     *
     * @since 1.0.0
     * @author Actually Portals
     */
    @SubscribeEvent
    public static void RegisterGooMCommands(@NotNull GCCGooMRegisterCommandsEvent event) {

        // Find the singleton ASI Root
        ASICommandRoot asiCommands = ActuallySizeInteractions.getInstance().getCommands();
        GCMRootNode asiRoot = asiCommands.getRoot();
        event.addRoot(asiRoot);

        // Add branches to the ASI Root
        asiRoot.addNode(new ASCPreferencesNode());

        // Build ASI Root /help
        asiRoot.getHelp().activatePrefix(true, null);
        asiRoot.getHelp().log(FriendlyFeedbackCategory.INFORMATION, "$rAdd cross-size gameplay to minecraft ;) ");
        asiRoot.getHelp().activatePrefix(false, null);
        for (String helpLine : OotilityNumbers.chop("Actually Size Interactions aims to bring the feel of giants and tinies to the game, embracing the unfairness and irresponsibility of pitting together beegs and smols <3 ", GCCCommandRegistry.HELP_PARAGRAPH_WIDTH, "$b")) {
            asiRoot.getHelp().log(FriendlyFeedbackCategory.INFORMATION, helpLine); }
    }
}
