# LilisAzureNBT (LAN)

一个基于 **AzureFlow** 的 Minecraft Spigot 插件（1.20），将 `AzureFlow.data.*` 格式的深层 NBT 键自动暴露（映射）为扁平化键名，使任意第三方插件无需依赖 AzureFlow 即可读取自定义物品数据。

> 例如：`AzureFlow.data.icon` → `icon`，`AzureFlow.data.model` → `model`

## 特性

- **异步高性能**：基于 `WorkStealingPool` 并发处理 NBT，充分利用多核
- **定时扫描**：可配置间隔，自动更新在线玩家背包与周围掉落物
- **事件驱动**：拾取物品 / 攻击实体时触发安全更新
- **防重复处理**：通过 `lan.update` 标记避免同一物品反复处理
- **键映射缓存**：`ConcurrentHashMap` 缓存减少重复计算
- **热重载**：`/lan reload` 热重载所有配置

## 依赖

| 依赖 | 说明 |
|------|------|
| **Spigot 1.20+** | 服务端 API |
| **AzureFlow** | 提供 `AzureFlow.data.*` NBT 数据 |
| **LilisLib** | LozinLilis 工具库（NBT / YAML / 日志） |

缺失依赖时插件自动禁用。

## 安装

1. 确保已装 Spigot 1.20+、[AzureFlow](https://github.com/RokukoOvO/AzureFlow)、LilisLib
2. 放入 `plugins/` 目录并重启 / reload
3. 编辑 `plugins/Lilis-AzureNBT-Lite/nbt.yml` 配置键映射

## 配置

### config.yml

```yaml
debug: false       # 调试模式（开启输出详细 NBT）
interval: "1m"     # 覆盖刷新间隔，支持 h / m / s / ms
radius: 5          # 玩家周围掉落物扫描半径
```

### nbt.yml

```yaml
# AzureFlow.data 下的键名 → 暴露后键名
icon: "icon"
model: "model"
```

## 命令（仅 OP）

| 命令 | 说明 |
|------|------|
| `/lan expose` | 强制更新背包与周围掉落物 NBT |
| `/lan reload` | 热重载配置和键映射 |

## 构建

```bash
mvn clean package
```

## 作者

**LozinLilis** · QQ 3531557655