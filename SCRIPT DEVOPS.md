SCRIPT DEVOPS

git clone https://github.com/pascotterafaaa/biblioteca_apiJava.git

git clone https://github.com/pascotterafaaa/biblioteca_SQLDB.git


--entrar na pasta do java
cd biblioteca_apiJava
docker build -t astrotrack-app .

-- entrar na basta do banco
cd astrotranck_sql 
docker build -t astrotrack-db .

--acompanhar os logs pelo Docker composse
docker compose up --build

-- comando para criar uma rede
Docker create network minha-rede

--comando para rodar o container de java
 docker run -d --name biblioteca-api --network minha-rede -p 8080:8080 -e SPRING_DATASOURCE_URL=jdbc:mysql://biblioteca-mysql:3306/biblioteca_db -e SPRING_DATASOURCE_USERNAME=root  -e SPRING_DATASOURCE_PASSWORD=senha123  rm566548-biblioteca-api:1.0

--comando para rodar o container do banco
docker run -d  --name biblioteca-mysql  --network minha-rede  -p 3306:3306  -e MYSQL_ROOT_PASSWORD=senha123  biblioteca-mysql

--AZURE CLI
az login

az group create --name rg-cp4-dimdim --location canadacentral

az acr create --resource-group rg-cp4-dimdim --name cp4rm566548 --sku Standard --location canadacentral --public-network-enabled true  --admin-enabled true

az acr login --name cp4rm566548

docker tag biblioteca-mysql cp4rm566548.azurecr.io/rm566548-biblioteca-mysql:img1

docker tag biblioteca-api:1.0 cp4rm566548.azurecr.io/rm566548-biblioteca-api:img1

docker push cp4rm566548.azurecr.io/rm566548-biblioteca-mysql:img1

docker push cp4rm566548.azurecr.io/rm566548-biblioteca-api:img1

-- listar os repositórios que foi adicionado no azure
az acr repository list --name cp4rm566548 --output table

rodar o script de criar o storage account
chmod +x 04-criar-storage-sh
./04-criar-storage-sh


--ver os logs dos acis
az container logs --resource-group "rg-cp4-dimdim" --name "rm566548-aci-biblioteca-api"

az container logs --resource-group "rg-cp4-dimdim" --name "rm566548-aci-biblioteca-mysql"

--entrar no mysql
az container exec --resource-group "rg-cp4-dimdim" --name "rm566548-aci-biblioteca-mysql" --exec-command "/bin/sh"

az container exec --resource-group "rg-cp4-dimdim" --name "rm566548-aci-biblioteca-api" --exec-command --exec-command "/bin/sh"

logar no banco
mysql -u root -psenha123

USE biblioteca_db


post
curl -X POST http://rm566548-aci-biblioteca-api.canadacentral.azurecontainer.io:8080/api/livros \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Dom Casmurro",
    "autor": "Machado de Assis",
    "isbn": "9788535902778",
    "quantidadeDisponivel": 5
  }'

get
curl -X GET http://rm566548-aci-biblioteca-api.canadacentral.azurecontainer.io:8080/api/livros

put
curl -X PUT http://rm566548-aci-biblioteca-api.canadacentral.azurecontainer.io:8080/api/livros/1 \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Dom Casmurro - Edicao Especial",
    "autor": "George",
    "isbn": "9788535902778",
    "quantidadeDisponivel": 
  }'

delete
curl -X DELETE http://rm566548-aci-biblioteca-api.canadacentral.azurecontainer.io:8080/api/livros/1





