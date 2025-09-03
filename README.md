# 🎮 API de Recomendação de Jogos

## Como rodar
1. Clone o repositório
2. Abra no IntelliJ ou Eclipse
3. Rode com `mvn spring-boot:run` ou pelo botão de Run
4. Acesse `http://localhost:8080/jogos`

## Rotas
| Método | Endpoint       | Descrição                  |
|--------|---------------|----------------------------|
| GET    | /jogos        | Lista todos os jogos       |
| GET    | /jogos/{id}   | Busca jogo por ID          |
| POST   | /jogos        | Adiciona novo jogo         |
| PUT    | /jogos/{id}   | Atualiza jogo existente    |
| DELETE | /jogos/{id}   | Remove jogo                |

## Exemplo de POST
```json
{
  "nome": "God of War",
  "genero": "Ação",
  "nota": 9.5,
  "recomendacao": "História envolvente"
}