package cn.cyanbukkit.areyoudie.common.webapi;

import cn.cyanbukkit.areyoudie.common.PluginBootstrap;
import cn.cyanbukkit.areyoudie.common.config.ConfigManager;
import cn.cyanbukkit.areyoudie.common.utils.LoggerUtil;
import spark.Spark;

public class WebServer {
    private final PluginBootstrap bootstrap;
    private final ConfigManager configManager;

    public WebServer(PluginBootstrap bootstrap, ConfigManager configManager) {
        this.bootstrap = bootstrap;
        this.configManager = configManager;
    }

    public void start() {
        // Run in a separate thread to avoid blocking main thread, though Spark does this internally,
        // it's good practice to ensure we don't hold up the enabling process if port binding takes time.
        new Thread(() -> {
            try {
                int port = configManager.getPort();
                Spark.port(port);
                
                // Define routes
                Spark.get("/areyoudie", (req, res) -> {
                    res.type("application/json");
                    return String.format("{\"status\": \"alive\", \"message\": \"%s\", \"server_type\": \"%s\"}",
                            configManager.getResponseMessage(),
                            bootstrap.getServerType());
                });

                // Error handling
                Spark.exception(Exception.class, (exception, request, response) -> {
                    LoggerUtil.error("Web服务器处理请求时发生错误", exception);
                });

                Spark.awaitInitialization();
                LoggerUtil.info("Web服务器已启动，监听端口: " + port);
            } catch (Exception e) {
                LoggerUtil.error("无法启动Web服务器", e);
            }
        }).start();
    }

    public void stop() {
        Spark.stop();
        LoggerUtil.info("Web服务器已停止");
    }
}
