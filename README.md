# Projeto Biblioteca API & MySQL no Azure (ACR & ACI) 

Este projeto consiste em uma API Java (Spring Boot) integrada a um banco de dados MySQL rodando em containers no **Azure Container Instances (ACI)** com suporte à **persistência de dados via Azure Storage Account (File Share)**.

Arquivos **JSON**, **SCRIPT** e **DDL** estão na pasta **Entrega**
---

## 👥 Integrantes do Grupo Petcare360

* **Nome:** Luis Guilherme Borges Silva - **RM:** 566548
* **Nome:** Leonardo Zerbinatti de Sales - **RM:** RM562992
* **Nome:** Rafael Pascotte Mercadante - **RM:** RM564928
* **Nome:** Rafael de Freitas Moraes - **RM:** RM563210

---

## 📋 Pré-requisitos
* [Docker](https://www.docker.com/) instalado na máquina local.
* [Azure CLI](https://docs.microsoft.com/pt-br/cli/azure/install-azure-cli) instalada e autenticada (`az login`).
* Acesso ao Azure Cloud Shell.

---

##  How To: Docker Build & Push para o Azure Container Registry (ACR)

Abaixo estão as instruções para compilar as imagens Docker da aplicação e do banco de dados na sua máquina local e enviá-las para o seu registro de containers na nuvem (ACR).

### 1. Autenticar no Azure Container Registry (ACR)
Antes de enviar as imagens, realize o login no seu registro da Azure via terminal:

```bash
az acr login --name cp4rm566548
```

### 2. Build e Push das imagens (MySQL e Java)
Navegue até a pastar do banco de dados (onde está o Dockerfile do MySQL) e execute os comandos:


```bash
cd biblioteca_api
docker build -t biblioteca-api .
```
e depois
```bash
cd biblioteca-mysql
docker build -t biblioteca-mysql .
```

### Comando para rodar o container de java
```bash
docker run -d --name biblioteca-api --network minha-rede -p 8080:8080 -e SPRING_DATASOURCE_URL=jdbc:mysql://biblioteca-mysql:3306/biblioteca_db -e SPRING_DATASOURCE_USERNAME=root  -e SPRING_DATASOURCE_PASSWORD=senha123  rm566548-biblioteca-api:1.0
```

--- Comando para rodar o container do banco
```bash
docker run -d  --name biblioteca-mysql  --network minha-rede  -p 3306:3306  -e MYSQL_ROOT_PASSWORD=senha123  biblioteca-mysql
```
---

### Azure CLI
```
az login

--criar o resource group
az group create --name rg-cp4-dimdim --location canadacentral

--criar o acr
az acr create --resource-group rg-cp4-dimdim --name cp4rm566548 --sku Standard --location canadacentral --public-network-enabled true  --admin-enabled true

--logar no acr
az acr login --name cp4rm566548

--marcar o acr do banco
docker tag biblioteca-mysql cp4rm566548.azurecr.io/rm566548-biblioteca-mysql:img1

--marcar o acr do java
docker tag biblioteca-api:1.0 cp4rm566548.azurecr.io/rm566548-biblioteca-api:img1

--subir o acr do banco
docker push cp4rm566548.azurecr.io/rm566548-biblioteca-mysql:img1

--subir acr do java
docker push cp4rm566548.azurecr.io/rm566548-biblioteca-api:img1
```
