#!/usr/bin/env bash
set -e

source ./01-variaveis.sh

ACR_LOGIN_SERVER=$(az acr show \
  --name "$ACR_NAME" \
  --query loginServer \
  --output tsv)

ACR_USERNAME=$(az acr credential show \
  --name "$ACR_NAME" \
  --query username \
  --output tsv)

ACR_PASSWORD=$(az acr credential show \
  --name "$ACR_NAME" \
  --query "passwords[0].value" \
  --output tsv)

DB_FQDN=$(az container show \
  --resource-group "$RESOURCE_GROUP" \
  --name "$DB_ACI_NAME" \
  --query ipAddress.fqdn \
  --output tsv)

az container create \
  --resource-group "$RESOURCE_GROUP" \
  --name "$API_ACI_NAME" \
  --image "$ACR_LOGIN_SERVER/$API_IMAGE_NAME" \
  --os-type Linux \
  --cpu 1 \
  --memory 2 \
  --registry-login-server "$ACR_LOGIN_SERVER" \
  --registry-username "$ACR_USERNAME" \
  --registry-password "$ACR_PASSWORD" \
  --dns-name-label "$API_ACI_NAME" \
  --ports 8080 \
  --environment-variables \
    SPRING_DATASOURCE_URL="jdbc:mysql://$DB_FQDN:3306/$MYSQL_DATABASE?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC" \
    SPRING_DATASOURCE_USERNAME="$MYSQL_USER" \
  --secure-environment-variables \
    SPRING_DATASOURCE_PASSWORD="$MYSQL_PASSWORD"
