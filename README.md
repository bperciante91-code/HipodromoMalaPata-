# Hipódromo MalaPata

Sistema de gestión de carreras hípicas y apuestas, desarrollado en equipo (Universidad ORT Uruguay) aplicando arquitectura MVP (Model-View-Presenter) y patrones de diseño clásicos.

## Stack técnico

- **Backend:** Java + Spring Boot
- **Comunicación en tiempo real:** Server-Sent Events (SSE)
- **Arquitectura:** MVP (Model-View-Presenter)

## Patrones de diseño aplicados

- **Singleton** — `Fachada`, punto de acceso único al sistema
- **Observer** — notificaciones en tiempo real a las vistas vía SSE
- **State** — ciclo de vida de una carrera modelado mediante `Estado` (enum)
- **Strategy / Polimorfismo** — modalidades de apuesta (`Simple`, `Triple`, `Super`) como subclases de `Modalidad`
- **Command** — comunicación entre Presenter y View mediante `Command`/`Commands`

## Funcionalidades

- Login diferenciado para administradores y jugadores
- Gestión de jornadas y carreras
- Sistema de apuestas con múltiples modalidades
- Cálculo de dividendos
- Actualización en tiempo real del estado de las carreras (SSE)
- Manejo de excepciones de negocio con `IngresoInvalidoException`

## Estructura del proyecto

\`\`\`
ObligatorioHipodromo/
├── config/          # Configuración de Spring
├── dtos/            # Objetos de transferencia de datos
├── modelo/          # Entidades y lógica de negocio
├── observador/       # Patrón Observer
└── presentador/      # Presenters y Commands (patrón MVP)
\`\`\`

## Cómo correrlo localmente

\`\`\`bash
git clone https://github.com/bperciante91-code/HipodromoMalaPata.git
cd HipodromoMalaPata/ObligatorioHipodromo
./mvnw spring-boot:run
\`\`\`

La aplicación va a estar disponible en `http://localhost:8080`.

## Autores

- [Bruno Perciante](https://github.com/bperciante91-code)
- Pagani
