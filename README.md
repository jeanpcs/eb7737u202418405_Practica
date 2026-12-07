# eb7737u202418405 – MineTrack Platform (Southern Copper)

RESTful API for equipment monitoring built with Java 25, Spring Boot 3.5, Spring Data JPA and MySQL.
It follows Domain-Driven Design with bounded contexts (`shared`, `inventory`, `monitoring`), CQRS and an Anti-Corruption Layer.

## Endpoints
- `POST /api/v1/equipment-records` – registers an equipment record.
- `GET  /api/v1/equipments` – lists all equipments.
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Run
1. Start MySQL (user/password in `application.properties`). Schema `southern` is auto-created.
2. Run `Eb7737u202418405Application`.

## Author
- **Full name:** Jean Pierre Condor Sandoval
- **GitHub:** @jeanpcs
- **NRC:** 7737
- **Student code:** u202418405