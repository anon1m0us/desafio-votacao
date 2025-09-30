# Desafio Votação - Spring Boot

Implementação do desafio de votação para cooperativas.

## Como executar

1. Build & run:
```bash
mvn -B package
java -jar target/desafio-votacao-1.0.0.jar
```
ou durante desenvolvimento:
```bash
mvn spring-boot:run
```

2. H2 Console: http://localhost:8080/h2-console
JDBC URL: `jdbc:h2:file:./data/votacao`

## Endpoints (API v1)
- `POST /api/v1/pautas` - criar pauta
- `POST /api/v1/pautas/{id}/sessao?duracao={segundos}` - abrir sessão (default 60s)
- `POST /api/v1/votos` - registrar voto
- `GET /api/v1/pautas/{id}/resultado` - obter resultado
- `GET /api/v1/valida-cpf/{cpf}` - fake client (bônus)

### Exemplos curl
Criar pauta:
```
curl -X POST http://localhost:8080/api/v1/pautas -H "Content-Type: application/json" -d '{"titulo":"Compra","descricao":"Compra X"}'
```

Abrir sessão (120s):
```
curl -X POST "http://localhost:8080/api/v1/pautas/1/sessao?duracao=120"
```

Votar:
```
curl -X POST http://localhost:8080/api/v1/votos -H "Content-Type: application/json" -d '{"pautaId":1,"associadoId":"11122233344","voto":"SIM"}'
```

Resultado:
```
curl http://localhost:8080/api/v1/pautas/1/resultado
```

Validar CPF (fake):
```
curl http://localhost:8080/api/v1/valida-cpf/11122233344
```

## Observações de projeto
- Persistência com H2 em arquivo para não perder dados após restart.
- Indices em colunas de voto para performance em cenários de alto volume.
- API versionada via prefixo `/api/v1` (estratégia simples e compatível com cliente mobile).
- Fake CPF client implementado para o bônus 1 (retorna ABLE_TO_VOTE/UNABLE_TO_VOTE aleatoriamente ou 404 para CPF com formato inválido).
- CommandLineRunner parametrizável via `app.autocreate.session`.

## CI
Arquivo GitHub Actions em `.github/workflows/ci.yml` inclui build e testes.
