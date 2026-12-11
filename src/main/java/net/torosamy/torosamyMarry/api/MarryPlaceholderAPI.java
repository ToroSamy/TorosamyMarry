package net.torosamy.torosamyMarry.api;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.torosamy.torosamyMarry.TorosamyMarry;
import net.torosamy.torosamyMarry.utils.ConfigUtil;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class MarryPlaceholderAPI extends PlaceholderExpansion {
    @Override
    public @NonNull String getIdentifier() {
        return "marry";
    }

    @Override
    public @NonNull String getAuthor() {
        return "Torosamy";
    }

    @Override
    public @NonNull String getVersion() {
        return TorosamyMarry.getInstance().getDescription().getVersion();
    }
    
    @Override
    public @Nullable String onRequest(OfflinePlayer player, @NonNull String params) {
        if (player == null) {
            return null;
        }
        
        if ("status".equals(params)) {
            return MarryAPI.isMarried(player.getName()) ?
                    ConfigUtil.langConfig.placeholderApiMarried :
                    ConfigUtil.langConfig.placeholderApiUnmarried;
        }
        return null;    
    }
    
    @Override
    public @Nullable String onPlaceholderRequest(Player player, @NonNull String params) {
        return onRequest(player, params);
    }
}
