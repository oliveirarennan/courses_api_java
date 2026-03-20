# API de Gerenciamento de Cursos

Esta é uma API RESTful desenvolvida para o gerenciamento de cursos. Ela fornece os endpoints necessários para criar, listar, buscar, atualizar e remover cursos, além de permitir a alteração rápida do status (ativo/inativo) de um curso específico.

## 🚀 Tecnologias Envolvidas

O projeto foi construído utilizando o ecossistema moderno do Java:

- **Java 21**
- **Spring Boot 3**
- **Spring Web** (para a construção da API REST)
- **Spring Validation** (para validação dos dados de entrada)
- **Tratamento de Exceções:** Retornos padronizados com mensagens de erro customizadas.

## 🛣️ Rotas Disponíveis (Endpoints)

Abaixo estão listadas todas as rotas mapeadas a partir do caminho base `/courses`.

| Verbo HTTP | Rota                   | Descrição                                       |
| :--------- | :--------------------- | :---------------------------------------------- |
| **POST**   | `/courses/`            | Cria um novo curso no sistema.                  |
| **GET**    | `/courses/`            | Lista os cursos. Permite busca filtrada.        |
| **PUT**    | `/courses/{id}`        | Atualiza os dados de um curso existente.        |
| **PATCH**  | `/courses/{id}/active` | Inverte o status de ativação do curso (Toggle). |
| **DELETE** | `/courses/{id}`        | Remove um curso do sistema.                     |

## ⚙️ Tratamento de Erros

A API possui um encapsulamento de erros seguro. Caso ocorra alguma falha de validação ou regra de negócio em qualquer um dos endpoints, a API retornará o status **`400 Bad Request`** acompanhado de um payload contendo os detalhes do erro, no seguinte formato:
