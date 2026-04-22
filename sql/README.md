# SQL 初始化说明

当前项目统一使用 PostgreSQL。日常只需要看 `sql` 根目录下这 4 个脚本。

## 脚本清单

| 顺序 | 脚本 | 执行位置 | 作用 | 必需 |
| --- | --- | --- | --- | --- |
| 0 | `00_create_databases.sql` | 默认库 `postgres` | 创建 `ry-cloud`、`ry-config` | 是 |
| 1 | `01_ry_cloud_schema_data.sql` | 数据库 `ry-cloud` | 创建若依系统表、Quartz 表并插入基础数据 | 是 |
| 2 | `02_ry_config_schema_data.sql` | 数据库 `ry-config` | 创建 Nacos 配置表并插入基础配置和新增业务服务配置 | 是 |
| 3 | `03_ry_seata_optional.sql` | 数据库 `ry-seata` | 创建 Seata 表 | 否 |

## GUI 工具执行方式

适用于 DBeaver、Navicat、DataGrip、pgAdmin。

### 1. 创建数据库

先连接默认库 `postgres`。

优先建议用 GUI 工具创建数据库：

- `ry-cloud`
- `ry-config`

如果你的工具允许非事务执行，也可以执行：

```text
sql/00_create_databases.sql
```

如果报错：

```text
CREATE DATABASE cannot run inside a transaction block
```

就不要用脚本创建数据库，直接用 GUI 工具右键创建数据库。

### 2. 初始化 ry-cloud

切换到 `ry-cloud` 数据库，执行：

```text
sql/01_ry_cloud_schema_data.sql
```

### 3. 初始化 ry-config

切换到 `ry-config` 数据库，执行：

```text
sql/02_ry_config_schema_data.sql
```

如果之前导入失败过，可以直接重新执行第 2、3 步。`01_ry_cloud_schema_data.sql` 会重建若依和 Quartz 表，`02_ry_config_schema_data.sql` 会重建 Nacos 配置表。

### 4. 可选初始化 ry-seata

只有启用 Seata 时需要。

先创建并切换到 `ry-seata` 数据库，然后执行：

```text
sql/03_ry_seata_optional.sql
```

## 导入后检查

`ry-cloud` 应包含：

- `sys_user`
- `sys_role`
- `sys_menu`
- `sys_dept`
- `sys_config`
- `qrtz_job_details`

`ry-config` 应包含：

- `config_info`
- `users`
- `roles`
- `permissions`

`config_info` 中应有：

- `application-dev.yml`
- `ruoyi-gateway-dev.yml`
- `ruoyi-system-dev.yml`
- `ruoyi-crm-dev.yml`
- `ruoyi-member-dev.yml`
- `ruoyi-mall-dev.yml`
- `ruoyi-order-dev.yml`
- `ruoyi-pay-dev.yml`
- `ruoyi-cs-dev.yml`
- `ruoyi-ai-dev.yml`

## 旧脚本

旧脚本已经统一移到：

```text
sql/legacy
```

这些文件只作为来源备份，不建议日常执行。
