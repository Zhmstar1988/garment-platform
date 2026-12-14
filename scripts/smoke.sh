#!/bin/bash
# 微服务健康检查 / 冒烟测试
set -e

BASE_URL="${BASE_URL:-http://localhost:8080}"
SERVICES=("auth" "user" "order" "hr" "attendance" "payroll" "warehouse" "inspection" "notification" "search" "ops")

echo "========================================="
echo "  冒烟测试 - Gateway: ${BASE_URL}"
echo "========================================="

PASS=0
FAIL=0

for svc in "${SERVICES[@]}"; do
  URL="${BASE_URL}/api/${svc}/actuator/health"
  STATUS=$(curl -s -o /dev/null -w "%{http_code}" "${URL}" --connect-timeout 5 || echo "000")
  if [ "$STATUS" = "200" ]; then
    echo "  [PASS] ${svc} -> ${STATUS}"
    PASS=$((PASS+1))
  else
    echo "  [FAIL] ${svc} -> ${STATUS}"
    FAIL=$((FAIL+1))
  fi
done

echo ""
echo "总计: PASS=${PASS}, FAIL=${FAIL}"
[ "${FAIL}" -eq 0 ] && echo "✓ 所有服务健康" || echo "✗ 部分服务异常"
[ "${FAIL}" -eq 0 ]
