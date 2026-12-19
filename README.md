# Motor de reservas

Backend de reservas para restaurantes que nunca permite overbooking.

> Estado: fase 1, dominio y lógica en Java puro.

## Cómo ejecutarlo

Requisitos: Java 21 y Maven.

```bash
mvn test
```

## Estructura

```
src/main/java/com/reservas/
├── modelo/         Mesa, Cliente, FranjaHoraria, Reserva, Restaurante, EstadoReserva
├── repositorio/    ReservaRepository (interfaz) + implementación en memoria
├── servicio/       ReservaService: la lógica de negocio
└── excepciones/    Errores de dominio
```

## Decisiones técnicas

- **Records para lo inmutable** (`Mesa`, `Cliente`, `FranjaHoraria`) y una clase normal para `Reserva`, que cambia de estado.
- **Las validaciones van en los constructores**, así no puede existir un objeto inválido.
- **Franjas semiabiertas `[inicio, fin)`**: una reserva que acaba a las 22:30 no choca con otra que empieza a las 22:30.
- **Se asigna la mesa libre más pequeña que cabe**, para no gastar una mesa de 8 en una pareja.
- **El repositorio es una interfaz**: en la fase 3 se cambia la implementación en memoria por PostgreSQL sin tocar `ReservaService`.

## Hoja de ruta

- [x] Fase 1: dominio y lógica en Java puro con JUnit
- [ ] Fase 2: API REST con Spring Boot
- [ ] Fase 3: persistencia con PostgreSQL y JPA
- [ ] Fase 4: concurrencia (sin overbooking bajo carga) y Testcontainers
- [ ] Fase 5: Docker, CI con GitHub Actions y despliegue
