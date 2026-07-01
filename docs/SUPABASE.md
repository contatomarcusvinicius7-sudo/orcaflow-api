# Supabase/Postgres — uso correto no OrçaFlow

O Supabase será usado como Postgres hospedado.

Regra de arquitetura:

```txt
Front React -> Spring Boot API -> Supabase Postgres
```

O frontend não deve acessar o Supabase direto.

## Passos no Supabase

1. Criar projeto no Supabase.
2. Ir em Project Settings > Database.
3. Copiar a connection string JDBC.
4. Configurar no backend:

```txt
SPRING_DATASOURCE_URL=jdbc:postgresql://HOST:5432/postgres?sslmode=require
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=SUA_SENHA
JWT_SECRET=SUA_CHAVE_GRANDE_AQUI
```

## Migração

O arquivo `src/main/resources/db/migration/V1__init_schema.sql` cria as tabelas.

O Flyway roda automaticamente quando a API inicia.

## Segurança

Mesmo usando Supabase, a segurança principal do SaaS fica no Spring Boot:

- JWT
- BCrypt
- filtro por `company_id`
- bloqueio de teste expirado
- sem cadastro público
