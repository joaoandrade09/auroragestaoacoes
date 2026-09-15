# Gestão de Ações

## Adicionais incluídos

- Controle de **preço médio**: toda compra recalcula a média ponderada da posição; uma venda reduz a quantidade e o valor investido sem alterar a média das ações que permanecem na carteira.
- Registro de operações pelo botão **Operar** na lista de ações, escolhendo compra ou venda, quantidade e preço.
- Tela de login no frontend. Ela cria uma sessão local no navegador e não substitui autenticação de segurança no backend.

API Spring Boot para cadastrar categorias e ações. O projeto foi organizado conforme as aulas 10, 11 e 12: não armazena segredos no Git, usa Liquibase para versionar o banco e possui ambiente Docker Compose com PostgreSQL.

## Configuração local

1. Crie o arquivo de variáveis: `Copy-Item .env.example .env`.
2. Troque `DB_PASSWORD` e `POSTGRES_PASSWORD` pela mesma senha local. Não envie o `.env` ao Git.
3. Na configuração de execução da IDE, cadastre `SPRING_PROFILES_ACTIVE=dev`, `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` e, se necessário, `BRAPI_TOKEN` com os valores do `.env`.
4. Execute `./mvnw.cmd test` no Windows ou `./mvnw test` no Linux/macOS.

O perfil `dev` lê a conexão por variáveis de ambiente. O Spring Boot não carrega o `.env` automaticamente: ele serve como referência para preencher as variáveis na IDE ou no terminal.

## Banco versionado

O changelog principal está em `src/main/resources/db/changelog/db.changelog-master.xml`. A migration inicial cria as tabelas `tb_categorias` e `acoes`. Novas mudanças devem ser feitas em outro arquivo da pasta `changes` e incluídas ao final do master; não altere um changeSet já executado.

## Docker

Com Docker Desktop em execução e o `.env` preenchido:

```powershell
docker compose config --services
docker compose up -d --build
docker compose ps
```

A API ficará em `http://localhost:8080` (ou na porta de `APP_PORT`). O PostgreSQL usa volume nomeado, então `docker compose down` preserva os dados. Use `docker compose down -v` apenas quando quiser apagar o banco local.

Para desenvolver pela IDE usando somente o banco em container:

```powershell
docker compose up -d postgres
```

Nesse caso, mantenha `DB_URL=jdbc:postgresql://localhost:5432/gestaoacoesdb` (ou ajuste a porta indicada em `POSTGRES_PORT`).
