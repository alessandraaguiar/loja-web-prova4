# Loja Web — Prova 4

Projeto acadêmico de e-commerce desenvolvido com Java 17, Servlets, JSP, JDBC, PostgreSQL e Docker.

## Requisitos
- Docker e Docker Compose
- GitHub Codespaces (para execução solicitada na atividade)

## Executar
```bash
docker compose up --build
```
A aplicação ficará disponível em `http://localhost:8080` (no Codespaces, abra a porta 8080 e altere a visibilidade para Public).

## Credenciais de teste
- E-mail: `admin@loja.com`
- Senha: `admin123`

## Funcionalidades
- Login consultando a tabela `usuario` do PostgreSQL.
- Listagem de produtos ativos do banco.
- Carrinho armazenado em `HttpSession` com atributo `carrinho`.
- Proteção das rotas por `AutenticacaoFilter`.
- `EncodingFilter` configurado antes do filtro de autenticação.
- `ServletContextListener` registra início da aplicação e testa conexão.
- `HttpSessionListener` contabiliza sessões ativas.
- Checkout e gravação de pedido/itens em transação JDBC; em caso de erro ocorre rollback e o carrinho é preservado.
- JSPs não executam SQL.

## Endpoints
- `GET /` página inicial pública
- `GET/POST /login`
- `GET /produtos`
- `GET/POST /carrinho`
- `GET /checkout`
- `POST /pedidos`
- `GET /logout`

## Banco de dados
O script `src/main/resources/db/init.sql` cria `usuario`, `produto`, `pedido` e `pedido_item` e inclui registros iniciais de teste.

## Encerrar
```bash
docker compose down
```
Para apagar também os dados persistidos do PostgreSQL:
```bash
docker compose down -v
```
