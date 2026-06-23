## Reto Jenkins - Automatización REST

El endpoint original reqres.in presenta restricciones de Cloudflare para clientes automatizados (403 con challenge JS).
Para garantizar la ejecución en Jenkins se utilizó un endpoint público alternativo con el mismo objetivo funcional (GET paramétrico de usuarios).

### Tecnologías
- Java
- Maven
- RestAssured
- Jenkinss

### Ejecución
```bash
mvn clean test
