package top.vulpine.safeMine;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;
import top.vulpine.safeMine.listener.MainListener;
import top.vulpine.safeMine.util.ActionParser;
import top.vulpine.safeMine.util.logger.LogLevel;
import top.vulpine.safeMine.util.logger.Logger;

public final class SafeMine extends JavaPlugin {

    @Getter
    private ActionParser actionParser;

    @Override
    public void onEnable() {

        saveDefaultConfig();

        Logger.init(LogLevel.valueOf(getConfig().getString("log_level", "INFO")));

        actionParser = new ActionParser(this);
        getServer().getPluginManager().registerEvents(new MainListener(this), this);

        Logger.system("SafeMine enabled successfully.");

    }
}
