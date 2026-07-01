# OrçaFlow API

Backend Spring Boot do MVP OrçaFlow Planejados.

## Stack

- Java 17+
- Spring Boot 3.3
- Spring Security + JWT
- Spring Data JPA
- PostgreSQL/Supabase
- Flyway

## Rodar local

Configure as variáveis no IntelliJ em `Run/Debug Configurations > Environment variables`:

```txt
SPRING_DATASOURCE_URL=jdbc:postgresql://db.PROJECT_REF.supabase.co:5432/postgres?sslmode=require;SPRING_DATASOURCE_USERNAME=postgres;SPRING_DATASOURCE_PASSWORD=SENHA;JWT_SECRET=orcaflow-jwt-secret-local-com-mais-de-32-caracteres-2026;CORS_ALLOWED_ORIGINS=http://localhost:5173,http://localhost:3000;APP_INTERNAL_SETUP_TOKEN=token-interno-local
```

Rode a classe:

```txt
br.com.orcaflow.api.OrcaFlowApiApplication
```

## Login demo local

O seed local cria:

```txt
admin@orcaflow.com.br
123456
```

Em produção com `SPRING_PROFILES_ACTIVE=prod`, o seed demo fica desligado.

## Docs

- `docs/ENDPOINTS.md`
- `docs/LOCAL_TESTS.ps1`
- `docs/DEPLOY.md`
- `docs/SUPABASE.md`
