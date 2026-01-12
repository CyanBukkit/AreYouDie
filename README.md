# AreYouDie - 存活检测混合插件 (Velocity/Spigot/Bungee)

> 这是一个超可爱的 Minecraft 跨平台存活检测插件，无论你是 Velocity、Spigot 还是 BungeeCord，只要装上我，就能随时通过 Web API 知道服务器还活着没！

## 📝 简介

**AreYouDie** 是一个轻量级的 Web API 服务插件。它会在你的 Minecraft 服务器（或代理端）开启一个 HTTP 端口，外部系统（比如网站前端、监控脚本）可以通过访问这个接口来检测服务器是否在线。

### ✨ 核心特性
- **三端通吃**：一个 JAR 包同时支持 Velocity、Spigot 和 BungeeCord，自动识别环境，是不是很贴心？
- **轻量高效**：内置 SparkJava 轻量级 Web 框架，独立线程运行，绝不卡主线程！
- **配置灵活**：端口、响应消息随便改。
- **开箱即用**：丢进去就能跑，无需复杂配置。

---

## 🚀 安装说明

1. 下载 `AreYouDie-1.0.0.jar`。
2. 将 JAR 文件放入服务器的 `plugins` 文件夹（Velocity/Spigot/Bungee 通用）。
3. 重启服务器。
4. 插件会自动生成配置文件 `plugins/AreYouDie/config.yml`。

---

## ⚙️ 配置文件解读

配置文件位于 `plugins/AreYouDie/config.yml`：

```yaml
server:
  port: 25575        # Web API 监听端口，默认 25575，如有冲突请修改
  host: "0.0.0.0"    # 监听地址，0.0.0.0 表示允许外网访问

message:
  response: "我还活着！" # API 返回的自定义消息内容

logging:
  enabled: true      # 是否在控制台打印日志
```

---

## 🔌 API 接口文档

前端或监控脚本可以通过以下接口与插件交互。

### 存活检测接口

- **接口地址**: `http://<服务器IP>:25575/areyoudie`
- **请求方式**: `GET`
- **Content-Type**: `application/json`

#### ✅ 成功响应 (200 OK)

返回 JSON 格式数据：

```json
{
  "status": "alive",
  "message": "我还活着！",
  "server_type": "velocity" 
}
```

**字段说明**:
- `status`: 固定为 `alive`，表示服务器存活。
- `message`: 配置文件中 `message.response` 的内容。
- `server_type`: 当前运行的服务器类型，可能是 `velocity`, `spigot`, 或 `bungee`。

---

## 💻 前端调用示例

写了一个简单的前端调用例子，复制粘贴就能用哦！( •̀ ω •́ )y

### JavaScript (Fetch API)

```javascript
// 定义接口地址
const apiUrl = 'http://localhost:25575/areyoudie';

// 发起请求
fetch(apiUrl)
  .then(response => {
    if (!response.ok) {
      throw new Error('网络请求失败，状态码: ' + response.status);
    }
    return response.json();
  })
  .then(data => {
    console.log('服务器状态:', data.status);
    console.log('服务器类型:', data.server_type);
    console.log('消息:', data.message);
    
    // 在页面上显示
    alert(`服务器(${data.server_type}) 正常运行中！\n消息: ${data.message}`);
  })
  .catch(error => {
    console.error('哎呀，服务器好像挂了或者连不上快联系家属:', error);
    alert('无法连接到服务器！');
  });
```

### 注意事项 (跨域 CORS)
如果你的前端网页部署在不同的域名下，可能会遇到跨域问题。本插件目前作为简单的监控端点，建议在后端转发请求，或者确保网络环境允许直接访问。

---

## 🎉 广告时间

**感谢支持！点点下面这个图片有惊喜哦！(*/ω＼*)**

[![广告](https://www.go176.net/content/uploadfile/202309/b5111695853313.png)](https://awacode.top/lyxy)
