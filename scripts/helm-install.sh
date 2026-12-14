#!/bin/bash
# Helm 安装脚本
set -e
helm install garment-platform ./deploy/helm/garment-platform \
  --namespace garment-platform \
  --create-namespace \
  --values ./deploy/helm/garment-platform/values.yaml \
  --wait --timeout 10m
echo "Helm install done."
