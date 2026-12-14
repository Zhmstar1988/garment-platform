#!/bin/bash
# =================================================================
# 服装生产管理微服务平台 - 本地一键部署脚本
# =================================================================
set -e

BASE_DIR=$(cd "$(dirname "$0")/.." && pwd)
cd "$BASE_DIR"

echo "========================================="
echo "  服装生产管理微服务平台 - 本地部署"
echo "========================================="

# 1. 启动基础设施
echo ""
echo "[1/4] 启动 Docker Compose 基础设施..."
cd infra/docker
docker compose up -d
echo "等待基础设施启动 (约 30s)..."
sleep 30
cd "$BASE_DIR"

# 2. 初始化数据库
echo ""
echo "[2/4] 初始化数据库..."
mysql -h 127.0.0.1 -P 3306 -u root -proot < db/schema-init.sql 2>/dev/null || \
  echo "数据库可能已初始化，跳过"

# 3. 编译构建所有微服务
echo ""
echo "[3/4] Maven 编译构建..."
mvn clean install -DskipTests -q

# 4. 启动各微服务
echo ""
echo "[4/4] 启动微服务..."
SERVICES=("gateway" "auth" "user" "order" "hr" "attendance" "payroll" "warehouse" "inspection" "notification" "search" "ops")
for svc in "${SERVICES[@]}"; do
  echo "  启动 ${svc}-service ..."
  (cd "apps/${svc}" && nohup mvn spring-boot:run > "../../logs/${svc}.log" 2>&1 &)
done

echo ""
echo "========================================="
echo "  部署完成！"
echo "========================================="
echo "  Nacos:     http://localhost:8848/nacos"
echo "  Gateway:   http://localhost:8080"
echo "  Sentinel:  http://localhost:8858"
echo "  Grafana:   http://localhost:3000"
echo "  Prometheus: http://localhost:9090"
echo "  Zipkin:    http://localhost:9411"
echo "  日志目录:  logs/"
echo "========================================="
