# CreeperNoBreak

一个适用于 Paper 1.21.8 的 Minecraft 插件，防止苦力怕爆炸破坏地形，同时保持 TNT、悦灵等其他实体的破坏效果。

## 功能特点

- ✅ 阻止苦力怕爆炸破坏方块
- ✅ 保留其他实体（TNT、悦灵等）的爆炸效果
- ✅ 可配置的爆炸效果保留
- ✅ 轻量级，性能友好
- ✅ 支持 Paper 1.21.8

## 安装方法

1. 下载最新的插件 JAR 文件
2. 将 JAR 文件放入服务器的 `plugins` 文件夹
3. 重启服务器
4. 插件会自动生成配置文件

## 配置

插件配置文件位于 `plugins/CreeperNoBreak/config.yml`：

```yaml
# 是否保留爆炸效果（声音、粒子等）
keep-explosion-effects: true

# 是否记录调试信息到控制台
debug: false
```

## 权限

- `creepernobreak.admin` - 插件管理权限（默认仅管理员拥有）

## 命令

- `/creepernobreak` 或 `/cnb` - 插件主命令

## 构建

本项目使用 Maven 进行构建。由于本地构建可能会遇到问题，建议使用 GitHub Actions 进行自动构建。

## 支持

如有问题，请在 [GitHub Issues](https://github.com/Evi233/creeper_no_break/issues) 中报告。

## 许可证

本项目采用 MIT 许可证 - 详见 [LICENSE](LICENSE) 文件。