package cn.cyanbukkit.areyoudie.spigot;

import cn.cyanbukkit.areyoudie.common.PluginBootstrap;
import cn.cyanbukkit.areyoudie.common.config.ConfigManager;
import cn.cyanbukkit.areyoudie.common.utils.LoggerUtil;
import cn.cyanbukkit.areyoudie.common.webapi.WebServer;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements PluginBootstrap {

    private ConfigManager configManager;
    private WebServer webServer;

    @Override
    public void onEnable() {
        // Set logger for common utils
        LoggerUtil.setLogger(getLogger());
        
        LoggerUtil.info("正在加载 AreYouDie (Spigot)...");

        // Initialize Config
        this.configManager = new ConfigManager(this);
        this.configManager.loadConfig();

        // Initialize WebServer
        this.webServer = new WebServer(this, this.configManager);
        this.webServer.start();

        LoggerUtil.info("AreYouDie (Spigot) 加载完成!");
    }

    @Override
    public void onDisable() {
        if (this.webServer != null) {
            this.webServer.stop();
        }
        LoggerUtil.info("AreYouDie (Spigot) 已卸载.");
    }

    @Override
    public String getServerType() {
        return "spigot";
    }
}
