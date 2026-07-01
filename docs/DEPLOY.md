# Deploy - OrçaFlow API

## Variáveis obrigatórias

Configure no Render/Railway:

```txt
SPRING_PROFILES_ACTIVE=prod
SPRING_DATASOURCE_URL=jdbc:postgresql://db.PROJECT_REF.supabase.co:5432/postgres?sslmode=require
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=SENHA_DO_SUPABASE
JWT_SECRET=gere-uma-chave-grande-e-secreta-com-mais-de-32-caracteres
CORS_ALLOWED_ORIGINS=https://seu-front.vercel.app
APP_INTERNAL_SETUP_TOKEN=gere-um-token-interno-forte-para-criar-empresas
```

## Health check

```txt
/actuator/health
```

## Comando de build

```bash
./mvnw clean package -DskipTests
```

Se não houver Maven Wrapper, use:

```bash
mvn clean package -DskipTests
```

## Comando de start

```bash
java -jar target/orcaflow-api-0.0.1-SNAPSHOT.jar
```

## Segurança

- Nunca coloque senha do Supabase no front.
- Nunca coloque `APP_INTERNAL_SETUP_TOKEN` no front.
- Front deve chamar apenas a API Spring Boot.
- Em produção, `CORS_ALLOWED_ORIGINS` deve ser apenas o domínio real do front.
