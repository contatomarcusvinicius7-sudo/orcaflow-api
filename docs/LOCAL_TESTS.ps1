$body = @{
  email = "admin@orcaflow.com.br"
  password = "123456"
} | ConvertTo-Json

$response = Invoke-RestMethod -Uri "http://localhost:8080/api/auth/login" -Method Post -ContentType "application/json" -Body $body
$token = $response.accessToken

Invoke-RestMethod -Uri "http://localhost:8080/api/clients" -Method Get -Headers @{ Authorization = "Bearer $token" }
Invoke-RestMethod -Uri "http://localhost:8080/api/customers" -Method Get -Headers @{ Authorization = "Bearer $token" }
Invoke-RestMethod -Uri "http://localhost:8080/api/budgets" -Method Get -Headers @{ Authorization = "Bearer $token" }
Invoke-RestMethod -Uri "http://localhost:8080/api/followups" -Method Get -Headers @{ Authorization = "Bearer $token" }
Invoke-RestMethod -Uri "http://localhost:8080/api/follow-ups" -Method Get -Headers @{ Authorization = "Bearer $token" }
Invoke-RestMethod -Uri "http://localhost:8080/api/dashboard/stats" -Method Get -Headers @{ Authorization = "Bearer $token" }
