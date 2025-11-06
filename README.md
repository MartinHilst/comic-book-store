# Comic Book Store API

API Java para checkpoint

## Autores

Ana Luiza de Paula Reis 552353
Isabella Gomes Menezes 552327
Martin Hilst 998451

## Criando .jar

```
mvn clean package
```

- Localizar o .jar em /target

```
java -Dspring.profiles.active=dev -jar target/app.jar
```

## Variáveis de ambiente

```
export DB_USER=root
export DB_PASSWORD=root_pwd
export DB_SERVER=localhost
export DB_PORT=3306
export DB_DATABASE=api
```

* Usando arquivo .env e carregando em ambiente bash (Linux/Mac)

```
export $(cat .env | xargs)
env | grep DB_
```

## Instalação

* Limpar e criar a pasta */target*

```
mvn clean package
```

* Configuração do Swagger

    - https://springdoc.org/properties.html

- application.properties

```
springdoc.swagger-ui.path=/
springdoc.swagger-ui.disable-swagger-default-url=true
```


## Navegação

### Executar a API

-  *Executando* **Maven**

```
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

-  *Instruções* **Docker Compose**

    -  https://devhints.io/docker-compose

```
docker compose up
docker compose up db
docker compose stop
```

### Documentação da API (Swagger)
- http://localhost:8080/swagger-ui.html


## Referencias

- https://springdoc.org/

