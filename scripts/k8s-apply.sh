#!/bin/bash
# K8s 基础资源应用脚本
set -e
kubectl apply -f ./deploy/k8s/base/namespace.yaml
kubectl apply -k ./deploy/k8s/base/
echo "K8s base resources applied."
