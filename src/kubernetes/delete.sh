 #!/bin/sh
echo "Delete manifests ..."

kubectl delete \
  -f events-service.yaml \
  -f ./kafka/kafka.yaml \
  -f proxy-service.yaml \
  -f movies-service.yaml \
  -f ingress.yaml \
  -f monolith.yaml \
  -f postgres.yaml \
  -f secret.yaml \
  -f postgres-init-configmap.yaml \
  -f configmap.yaml \
  -f namespace.yaml
# kubectl delete all --all -n cinemaabyss удаляет не вообще всё, а только узкий список базовых ресурсов (поды, деплойменты, сервисы, репликасеты, statefulset-ы, daemonset-ы и джобы)
# внутри указанного неймспейса, оставляя на месте конфигурации, секреты и диски (PVC)
# потом проблемы с запуском kafka
echo "End Delete manifests ..."