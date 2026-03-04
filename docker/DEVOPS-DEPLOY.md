# WMS — Deployment Guide

## Prerequisites
- Docker Engine 24+
- Docker Compose v2

---

## Step 1 — Load Images

```bash
docker load -i wms-images-YYYYMMDD-HHMM.tar
```

Verify:
```bash
docker images | grep wms
```

---

## Step 2 — Configure Environment

```bash
cp .env.example .env
nano .env
```

`.env` এ change করো:
```
DB_PASSWORD=your_strong_password_here
```

---

## Step 3 — Start

```bash
docker compose up -d
```

---

## Step 4 — Verify

```bash
# All containers running?
docker compose ps

# Auth service healthy?
curl -s http://localhost:8881/auth-ws/actuator/health

# Gateway up?
curl -s http://localhost:8880/actuator/health
```

---

## Common Commands

```bash
# Logs
docker compose logs -f
docker compose logs -f wms-user

# Restart single service
docker compose restart wms-user

# Stop (data preserved)
docker compose down

# Stop + remove volumes (fresh start)
docker compose down -v
```

---

## Ports

| Service      | Port |
|--------------|------|
| Gateway      | 8880 |
| Auth         | 8881 |
| User         | 8882 |
| Audit        | 8883 |
| Notification | 8884 |
| Setup        | 8885 |
| Warehouse    | 8886 |
| Report       | 8887 |
| PostgreSQL   | 5432 |
| Kafka        | 9092 |