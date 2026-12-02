 #!/bin/sh
echo "Run manifests ..."
#echo """
kubectl apply \
  -f namespace.yaml \
  -f configmap.yaml \
  -f postgres-init-configmap.yaml \
  -f secret.yaml \
  -f postgres.yaml \
  -f monolith.yaml \
  -f ingress.yaml \
  -f movies-service.yaml \
  -f proxy-service.yaml \
  -f ./kafka/kafka.yaml \
  -f events-service.yaml
#"""
echo "End run manifests ..."


#echo "Run helm keycloak ..."
#echo """
#helm upgrade --install chart ./ --namespace test --create-namespace --set "postgresql.auth.database=test1,postgresql.auth.username=test1,postgresql.auth.password=test1,
#accounts-app.ingress.enabled=true,accounts-app.ingress.hosts[0].host=accounts-app.test.local,
#accounts-app.ingress.hosts[0].paths[0].path=/,accounts-app.ingress.hosts[0].paths[0].pathType=ImplementationSpecific,
#keycloak.ingress.enabled=true,
#keycloak.ingress.hosts[0].host=keycloak.test.local,keycloak.ingress.hosts[0].paths[0].path=/,keycloak.ingress.hosts[0].paths[0].pathType=ImplementationSpecific,
#ui-bank-app.ingress.enabled=true,ui-bank-app.ingress.hosts[0].host=ui-bank-app.test.local,ui-bank-app.ingress.hosts[0].paths[0].path=/,ui-bank-app.ingress.hosts[0].paths[0].pathType=ImplementationSpecific" --dry-run=client --debug
#"""
#echo "Keycloak run TEST command executed."

#echo """
#helm upgrade --install chart ./ --namespace prod --create-namespace --set "postgresql.auth.database=test1,postgresql.auth.username=test1,postgresql.auth.password=test1,
#accounts-app.ingress.enabled=true,accounts-app.ingress.hosts[0].host=accounts-app.prod.local,
#accounts-app.ingress.hosts[0].paths[0].path=/,accounts-app.ingress.hosts[0].paths[0].pathType=ImplementationSpecific,keycloak.ingress.enabled=true,
#keycloak.ingress.hosts[0].host=keycloak.prod.local,keycloak.ingress.hosts[0].paths[0].path=/,keycloak.ingress.hosts[0].paths[0].pathType=ImplementationSpecific,
#ui-bank-app.ingress.enabled=true,ui-bank-app.ingress.hosts[0].host=ui-bank-app.prod.local,ui-bank-app.ingress.hosts[0].paths[0].path=/,ui-bank-app.ingress.hosts[0].paths[0].pathType=ImplementationSpecific" --dry-run=client --debug
#"""
#echo "Keycloak run PROD command executed."