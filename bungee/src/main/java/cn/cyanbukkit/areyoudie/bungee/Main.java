package cn.cyanbukkit.areyoudie.bungee;

import cn.cyanbukkit.areyoudie.common.PluginBootstrap;
import cn.cyanbukkit.areyoudie.common.config.ConfigManager;
import cn.cyanbukkit.areyoudie.common.utils.LoggerUtil;
import cn.cyanbukkit.areyoudie.common.webapi.WebServer;
import net.md_5.bungee.api.plugin.Plugin;

public class Main extends Plugin implements PluginBootstrap {

    private ConfigManager configManager;
    private WebServer webServer;

    @Override
    public void onEnable() {
        // Set logger for common utils
        LoggerUtil.setLogger(getLogger());
        
        LoggerUtil.info("正在加载 AreYouDie (BungeeCord)...");

        // Initialize Config
        this.configManager = new ConfigManager(this);
        this.configManager.loadConfig();

        // Initialize WebServer
        this.webServer = new WebServer(this, this.configManager);
        this.webServer.start();

        LoggerUtil.info("AreYouDie (BungeeCord) 加载完成!");
    }

    @Override
    public void onDisable() {
        if (this.webServer != null) {
            this.webServer.stop();
        }
        LoggerUtil.info("AreYouDie (BungeeCord) 已卸载.");
    }

    @Override
    public String getServerType() {
        return "bungee";
    }
}
