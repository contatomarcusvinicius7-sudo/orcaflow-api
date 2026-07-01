# OrçaFlow API - endpoints

Base local:

```txt
http://localhost:8080/api
```

## Auth

### Login

```http
POST /api/auth/login
```

Body:

```json
{
  "email": "admin@orcaflow.com.br",
  "password": "123456"
}
```

Retorna `accessToken`. Use nos próximos endpoints:

```txt
Authorization: Bearer SEU_TOKEN
```

## Dashboard

```http
GET /api/dashboard/stats
```

## Clientes

Rota oficial:

```http
GET /api/clients
POST /api/clients
GET /api/clients/{id}
```

Alias mantido para compatibilidade:

```http
GET /api/customers
POST /api/customers
GET /api/customers/{id}
```

## Orçamentos

```http
GET /api/budgets
POST /api/budgets
GET /api/budgets/{id}
PATCH /api/budgets/{id}/status
```

## Follow-ups

Rota oficial:

```http
GET /api/followups
PATCH /api/followups/{id}/done
```

Alias mantido:

```http
GET /api/follow-ups
PATCH /api/follow-ups/{id}/done
```

## Interno: criar empresa e usuário

Não é cadastro público. Só funciona se `APP_INTERNAL_SETUP_TOKEN` estiver configurado no backend.

```http
POST /api/internal/companies
X-Setup-Token: SEU_TOKEN_INTERNO
```

Body:

```json
{
  "companyName": "Marcenaria Exemplo",
  "userName": "Dono da Marcenaria",
  "email": "dono@empresa.com.br",
  "password": "SenhaTemporaria123",
  "trialDays": 14
}
```
