# Docker 基础环境

本目录已经配置好 RuoYi-Cloud 本地基础环境：

- PostgreSQL 16
- Redis 7
- Nacos 3.1.1

PostgreSQL 首次启动会自动创建并初始化：

- `ry-cloud`
- `ry-config`

## 启动

在项目根目录执行：

```powershell
docker compose -f docker\docker-compose.yml up -d ruoyi-postgres ruoyi-redis ruoyi-nacos
```

或进入 `docker` 目录执行：

```powershell
docker compose up -d ruoyi-postgres ruoyi-redis ruoyi-nacos
```

## 查看状态

```powershell
docker compose -f docker\docker-compose.yml ps
docker logs -f ruoyi-nacos
```

## 访问

- Nacos: http://localhost:8848/nacos
- PostgreSQL: `localhost:5432`
- Redis: `localhost:6379`

PostgreSQL 账号：

```text
username: postgresql
password: 123456
```

Redis 默认无密码。
