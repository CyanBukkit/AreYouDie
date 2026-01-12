package cn.cyanbukkit.areyoudie.velocity;

import cn.cyanbukkit.areyoudie.common.PluginBootstrap;
import cn.cyanbukkit.areyoudie.common.config.ConfigManager;
import cn.cyanbukkit.areyoudie.common.utils.LoggerUtil;
import cn.cyanbukkit.areyoudie.common.webapi.WebServer;
import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;

import java.io.File;
import java.nio.file.Path;
import java.util.logging.Logger;

@Plugin(
        id = "areyoudie",
        name = "AreYouDie",
        version = "1.0.0",
        authors = {"CyanBukkit"}
)
public class Main implements PluginBootstrap {

    private final ProxyServer server;
    private final org.slf4j.Logger logger; // Velocity uses SLF4J
    private final Path dataDirectory;
    
    private ConfigManager configManager;
    private WebServer webServer;
    private java.util.logging.Logger julLogger;

    @Inject
    public Main(ProxyServer server, org.slf4j.Logger logger, @DataDirectory Path dataDirectory) {
        this.server = server;
        this.logger = logger;
        this.dataDirectory = dataDirectory;
        
        // Bridge SLF4J to JUL for common module compatibility
        this.julLogger = Logger.getLogger("AreYouDie-Velocity");
        // Note: Simple bridging. In a real scenario, we might want to redirect JUL records to SLF4J.
        LoggerUtil.setLogger(this.julLogger);
    }

    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
        onEnable();
    }
    
    @Subscribe
    public void onProxyShutdown(ProxyShutdownEvent event) {
        onDisable();
    }

    @Override
    public void onEnable() {
        this.julLogger.info("正在加载 AreYouDie (Velocity)...");
        
        // Initialize Config
        this.configManager = new ConfigManager(this);
        this.configManager.loadConfig();
        
        // Initialize WebServer
        this.webServer = new WebServer(this, this.configManager);
        this.webServer.start();
        
        this.julLogger.info("AreYouDie (Velocity) 加载完成!");
    }

    @Override
    public void onDisable() {
        if (this.webServer != null) {
            this.webServer.stop();
        }
        this.julLogger.info("AreYouDie (Velocity) 已卸载.");
    }

    @Override
    public String getServerType() {
        return "velocity";
    }

    @Override
    public File getDataFolder() {
        return dataDirectory.toFile();
    }

    @Override
    public Logger getLogger() {
        return julLogger;
    }
}
