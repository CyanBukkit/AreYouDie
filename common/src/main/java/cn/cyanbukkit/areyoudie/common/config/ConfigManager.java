package cn.cyanbukkit.areyoudie.common.config;

import cn.cyanbukkit.areyoudie.common.PluginBootstrap;
import cn.cyanbukkit.areyoudie.common.utils.LoggerUtil;
import org.yaml.snakeyaml.Yaml;

import java.io.*;
import java.nio.file.Files;
import java.util.Map;

public class ConfigManager {
    private final PluginBootstrap bootstrap;
    private int port;
    private String responseMessage;
    private boolean loggingEnabled;

    public ConfigManager(PluginBootstrap bootstrap) {
        this.bootstrap = bootstrap;
    }

    public void loadConfig() {
        File dataFolder = bootstrap.getDataFolder();
        if (!dataFolder.exists()) {
            dataFolder.mkdirs();
        }

        File configFile = new File(dataFolder, "config.yml");
        if (!configFile.exists()) {
            saveDefaultConfig(configFile);
        }

        try (InputStream inputStream = new FileInputStream(configFile)) {
            Yaml yaml = new Yaml();
            Map<String, Object> data = yaml.load(inputStream);

            @SuppressWarnings("unchecked")
            Map<String, Object> server = (Map<String, Object>) data.get("server");
            this.port = (int) server.getOrDefault("port", 25575);

            @SuppressWarnings("unchecked")
            Map<String, Object> message = (Map<String, Object>) data.get("message");
            this.responseMessage = (String) message.getOrDefault("response", "我还活着！");

            @SuppressWarnings("unchecked")
            Map<String, Object> logging = (Map<String, Object>) data.get("logging");
            this.loggingEnabled = (boolean) logging.getOrDefault("enabled", true);

            LoggerUtil.info("配置加载完成: Port=" + port);
        } catch (Exception e) {
            LoggerUtil.error("加载配置文件失败", e);
            // Fallback defaults
            this.port = 25575;
            this.responseMessage = "我还活着！";
            this.loggingEnabled = true;
        }
    }

    private void saveDefaultConfig(File configFile) {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("config.yml")) {
            if (in != null) {
                Files.copy(in, configFile.toPath());
            } else {
                // Manually create if resource not found (should be there though)
                try (FileWriter writer = new FileWriter(configFile)) {
                    writer.write("server:\n");
                    writer.write("  port: 25575\n");
                    writer.write("  host: \"0.0.0.0\"\n");
                    writer.write("message:\n");
                    writer.write("  response: \"我还活着！\"\n");
                    writer.write("logging:\n");
                    writer.write("  enabled: true\n");
                }
            }
        } catch (IOException e) {
            LoggerUtil.error("无法保存默认配置文件", e);
        }
    }

    public int getPort() {
        return port;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public boolean isLoggingEnabled() {
        return loggingEnabled;
    }
}
