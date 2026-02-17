# API-BASE
A Api Base é um componente base para início de novas api' que usa como base o spring versão 3.5.9. Depende do funcionamento dos seguintes projetos:

* auth-keycloack (https://github.com/carlosmonteiro85/auth-keycloack)
* configserver (adicionar url projeto)

## Requisitos
* JDK 17
* MAVEN 3.9.2
* 
## Dependências pré-configuradas
* Spring Data
* Oauth2
* Spring Security
* Spring Web
* Spring Cloud openfeing
* Spring Devtoos
* Lombok
* H2
* Spring Doc
* ModelMapper
* Spring cloud config
* Spring bootstrap
* MAVEN 3.9.2

# Banco utilizado é o H2

## Dados de Acesso para Ambiente de Desenvolvimento (dev):

* Acessar o painel do h2 em "http://localhost:8080/h2-console"
* host: base
* Username: root
* pass: root

# Executando o projeto
## Siga a ordem abaixo para executar os projetos:
* Execultar o auth-keycloack
* Configurar um applycation.yml e execultar o config-server
* Em seguida, no código-fonte, execute o arquivo "main" do projeto como "Java application" ou execute o seguinte comando Maven:

# Documentação de endpoit (Swagger)
* O projeto utiliza o Swagger para a documentação. Após a aplicação estar em execução, a documentação pode ser encontrada em http://localhost:8080/swagger-ui/index.html.
* Em "Authorize", adicione o token JWT gerado no Keycloak e autorize. Após esse procedimento, os endpoints estarão liberados.