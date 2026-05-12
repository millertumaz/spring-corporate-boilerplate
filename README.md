# Spring Corporate Boilerplate

Boilerplate modular em Spring Boot para padronização de APIs corporativas.

> Artefato desenvolvido como parte do TCC do MBA em Engenharia de Software — USP/Esalq (Pecege).
> Pesquisa: **"Impacto de um Boilerplate Spring Boot na Produtividade de Desenvolvimento em Ambientes Corporativos"**

## Módulos

| Módulo | Status | Descrição |
|--------|--------|-----------|
| `core` | Implementado | Utilitários base, `ApiResponse<T>` padronizado |
| `exception-handler` | Implementado | `GlobalExceptionHandler`, `ErrorResponse`, `BusinessException` |
| `security` | Implementado | JWT filter, `JwtTokenProvider`, `SecurityAutoConfiguration` |
| `logging` | Em desenvolvimento | AOP logging para controllers REST |
| `api-versioning` | Planejado | Configuração de prefixo `/api/vN/` |
| `validation` | Planejado | Bean Validation com mensagens i18n |
| `test-support` | Planejado | Utilitários para testes de integração |
| `docs` | Planejado | Auto-configuração OpenAPI/Swagger |

## Como usar

Adicione o módulo desejado como dependência no `pom.xml` do seu projeto:

```xml
<dependency>
    <groupId>com.corporate.boilerplate</groupId>
    <artifactId>security</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

Configure no `application.yml`:

```yaml
boilerplate:
  security:
    jwt:
      secret: sua-chave-secreta-de-pelo-menos-256-bits
      expiration-ms: 86400000  # 24 horas
```

## Build local

```bash
mvn verify
```

## Requisitos

- Java 17+
- Maven 3.8+
- Spring Boot 3.2.x
