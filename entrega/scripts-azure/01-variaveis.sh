#!/usr/bin/env bash

export RM_PREFIX="rm566548"
export LOCATION="canadacentral"
export RESOURCE_GROUP="rg-cp4-dimdim"
export ACR_NAME="cp4rm566548"
export STORAGE_ACCOUNT="strm566548"
export FILE_SHARE_NAME="mysql-data"

export MYSQL_ROOT_PASSWORD="senha123"
export MYSQL_DATABASE="biblioteca_db"
export MYSQL_USER="biblioteca_user"
export MYSQL_PASSWORD="senha123"

export DB_ACI_NAME="${RM_PREFIX}-aci-biblioteca-mysql"
export API_ACI_NAME="${RM_PREFIX}-aci-biblioteca-api"
export DB_IMAGE_NAME="${RM_PREFIX}-biblioteca-mysql:img1"
export API_IMAGE_NAME="${RM_PREFIX}-biblioteca-api:img1"
