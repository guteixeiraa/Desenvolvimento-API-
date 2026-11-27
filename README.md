# AutoPonto

API REST para cadastro de veículos, feita como trabalho da faculdade. Com ela, é possível cadastrar, consultar, editar e excluir carros.

O projeto usa Java 17, Spring Boot, Spring Data JPA e MySQL.

## Como executar

Inicie o banco de dados com Docker:

```bash
docker compose up -d
```

Depois, rode a aplicação:

```bash
mvn spring-boot:run
```

A API fica disponível em `http://localhost:8080`.

## Rotas

| Método | Rota | Ação |
|---|---|---|
| POST | `/carros` | Cadastrar um carro |
| GET | `/carros` | Listar os carros |
| GET | `/carros/{id}` | Buscar um carro |
| PUT | `/carros/{id}` | Atualizar um carro |
| DELETE | `/carros/{id}` | Excluir um carro |

## Exemplo de cadastro

Envie um `POST` para `/carros` com os dados:

```json
{
  "marca": "Volkswagen",
  "modelo": "Golf",
  "anoFabricacao": 2020,
  "anoModelo": 2021,
  "motorizacao": "1.4 TSI"
}
```

Também é possível testar as rotas importando `postman/api-carros.postman_collection.json` no Postman.
