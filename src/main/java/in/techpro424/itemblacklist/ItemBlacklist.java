package in.techpro424.itemblacklist;

import com.mojang.brigadier.suggestion.SuggestionProvider;
import in.techpro424.itemblacklist.config.Config;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.commands.suggestions.SuggestionProviders;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import in.techpro424.itemblacklist.config.JsonOperations;
import in.techpro424.itemblacklist.util.ModCommandRegister;
import net.fabricmc.api.ModInitializer;

public class ItemBlacklist implements ModInitializer {
    public static final String MOD_ID = "item-blacklist";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final SuggestionProvider<CommandSourceStack> SUGGEST_BLACKLISTED_ITEMS = SuggestionProviders.serverOnly(
            (server, ctx, builder) -> SuggestionContext.suggest(Config.getBlacklist(), builder));

    @Override
    public void onInitialize() {
        JsonOperations.loadConfigFromFile();
        ModCommandRegister.registerCommands();
    }
    
}
