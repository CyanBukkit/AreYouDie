package cn.cyanbukkit.areyoudie.common;

public interface PluginBootstrap {
    void onEnable();
    void onDisable();
    String getServerType();
    java.io.File getDataFolder();
    java.util.logging.Logger getLogger();
}
