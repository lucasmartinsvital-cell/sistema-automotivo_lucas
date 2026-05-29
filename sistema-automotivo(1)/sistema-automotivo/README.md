# Sistema Automotivo - Gestão de Estoque de Veículos

Projeto CRUD em Java 17 + Spring Boot 3, baseado no trabalho de Object Oriented Programming.

## O que o sistema faz
- Cadastro e consulta de marcas
- Cadastro e consulta de modelos
- CRUD de veículos
- Filtros por marca, modelo, preço, ano e status
- Soft delete: ao excluir, o veículo vira DESCONTINUADO
- Swagger para testar a API no navegador

## Como executar rápido
1. Instale Java 17 e Maven.
2. Abra a pasta do projeto no VS Code ou IntelliJ.
3. Rode no terminal:

```bash
mvn spring-boot:run
```

4. Abra no navegador:

```text
http://localhost:8080/swagger-ui.html
```

## Banco de dados
Por padrão, o projeto usa H2 em memória, então roda sem instalar MySQL.
Para usar MySQL, edite `src/main/resources/application.properties` e troque a conexão conforme os comentários.

## Endpoints principais
- GET `/api/veiculos`
- GET `/api/veiculos/{id}`
- POST `/api/veiculos`
- PUT `/api/veiculos/{id}`
- PATCH `/api/veiculos/{id}/status?status=VENDIDO`
- DELETE `/api/veiculos/{id}`
- GET `/api/marcas`
- POST `/api/marcas`
- GET `/api/modelos?marcaId=1`
- POST `/api/modelos`

## Exemplo de JSON para cadastrar veículo
```json
{
  "idModelo": 1,
  "anoFabricacao": 2021,
  "cor": "Branco",
  "preco": 92000.00,
  "quilometragem": 35000,
  "status": "DISPONIVEL",
  "observacoes": "Único dono"
}
```

## Estrutura
```text
src/main/java/com/automotivo
├── controller
├── service
├── repository
├── model
├── dto
├── enums
└── spec
```
