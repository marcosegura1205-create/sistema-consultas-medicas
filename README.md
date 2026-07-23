# 🏥 Clinica DermaLux — Sistema de Gestión de Consultas Médicas

> Sistema web fullstack para la administración de pacientes, médicos y citas médicas.
> Desarrollado con **Spring Boot 4.1.0** en el backend y **Angular 19** en el frontend,
> aplicando arquitectura en capas, seguridad JWT, roles de acceso y modo oscuro en la UI.

---

## 📋 Tabla de Contenidos

- [🏥 Clinica DermaLux — Sistema de Gestión de Consultas Médicas](#-clinica-dermalux--sistema-de-gestión-de-consultas-médicas)
  - [📋 Tabla de Contenidos](#-tabla-de-contenidos)
  - [📖 Descripción General](#-descripción-general)
  - [🛠 Tecnologías Utilizadas](#-tecnologías-utilizadas)
    - [Backend](#backend)
    - [Frontend](#frontend)
  - [📁 Estructura del Proyecto](#-estructura-del-proyecto)
  - [🗄 Diagrama Entidad-Relación (Base de Datos)](#-diagrama-entidad-relación-base-de-datos)
  - [🧩 Diagrama UML de Clases (Backend)](#-diagrama-uml-de-clases-backend)
  - [🏗 Diagrama de Arquitectura del Sistema](#-diagrama-de-arquitectura-del-sistema)
  - [🔐 Diagrama de Flujo de Autenticación](#-diagrama-de-flujo-de-autenticación)
  - [📅 Diagrama de Flujo — Registro de Cita](#-diagrama-de-flujo--registro-de-cita)
  - [🔑 Roles y Permisos](#-roles-y-permisos)
  - [📅 Calendario de Citas en Dashboard](#-calendario-de-citas-en-dashboard)
  - [🌐 Endpoints REST API](#-endpoints-rest-api)
    - [🔐 Autenticación](#-autenticación)
    - [👥 Usuarios](#-usuarios)
    - [👨‍⚕️ Médicos](#️-médicos)
    - [🧑 Pacientes](#-pacientes)
    - [📅 Citas](#-citas)
    - [📊 Dashboard](#-dashboard)
    - [📈 Reportes](#-reportes)
  - [🗄 Base de Datos](#-base-de-datos)
    - [Script de creación (generado automáticamente por Hibernate con `ddl-auto=update`)](#script-de-creación-generado-automáticamente-por-hibernate-con-ddl-autoupdate)
  - [🚀 Instalación y Ejecución](#-instalación-y-ejecución)
    - [Requisitos previos](#requisitos-previos)
    - [1. Clonar el repositorio](#1-clonar-el-repositorio)
    - [2. Configurar la base de datos](#2-configurar-la-base-de-datos)
    - [3. Ejecutar el Backend](#3-ejecutar-el-backend)
    - [4. Ejecutar el Frontend](#4-ejecutar-el-frontend)
  - [🔑 Credenciales por Defecto](#-credenciales-por-defecto)
  - [⚙️ Variables de Entorno](#️-variables-de-entorno)
    - [Backend — `application.properties`](#backend--applicationproperties)
    - [Frontend — `environment.ts`](#frontend--environmentts)
  - [📌 Reglas de Negocio Importantes](#-reglas-de-negocio-importantes)
  - [👨‍💻 Autor](#-autor)

---

## 📖 Descripción General

**MedConsultas** es un sistema web de gestión de consultas médicas que permite:

- Administrar pacientes, médicos y citas desde una interfaz moderna en modo oscuro.
- Controlar el acceso mediante dos roles: **Administrador** y **Recepcionista**.
- Validar la disponibilidad de médicos según horarios fijos por día de semana.
- Prevenir conflictos de citas: un médico no puede atender a dos pacientes al mismo tiempo.
- Visualizar métricas en tiempo real desde un dashboard con estadísticas del sistema.
- Generar reportes de citas por médico, por fecha y pacientes registrados.

---

## 🛠 Tecnologías Utilizadas

### Backend
| Tecnología | Versión | Uso |
|---|---|---|
| Java | 25 | Lenguaje principal |
| Spring Boot | 4.1.0 | Framework principal |
| Spring Security | Incluido | Autenticación y autorización |
| Spring Data JPA | Incluido | Persistencia de datos |
| Hibernate | Incluido | ORM |
| MySQL | 8.x | Base de datos relacional |
| jjwt | 0.12.6 | Generación y validación de tokens JWT |
| ModelMapper | 3.2.0 | Mapeo entre entidades y DTOs |
| Lombok | Incluido | Reducción de código boilerplate |
| Maven | 3.x | Gestión de dependencias |

### Frontend
| Tecnología | Versión | Uso |
|---|---|---|
| Angular | 19 | Framework principal |
| TypeScript | 5.x | Lenguaje principal |
| SCSS/SASS | — | Estilos — modo oscuro |
| Bootstrap | 5.3.3 | Grid y utilidades CSS |
| Bootstrap Icons | — | Iconografía |
| Chart.js / ng2-charts | — | Gráficas en reportes |
| SweetAlert2 | — | Alertas y confirmaciones |
| @ng-select/ng-select | — | Selects con búsqueda |
| @auth0/angular-jwt | — | Decodificación de JWT |

---

## 📁 Estructura del Proyecto

```
consultas-medicas/
├── consultas-medicas_backend/
│   └── src/main/java/com/consultas/medicas/
│       ├── config/                  # Configuración de beans (ModelMapper, etc.)
│       ├── controller/              # Controllers REST
│       ├── dto/
│       │   ├── request/             # DTOs de entrada
│       │   └── response/            # DTOs de salida
│       ├── exception/               # Excepciones personalizadas y handler global
│       ├── model/
│       │   └── entity/              # Entidades JPA
│       ├── repository/              # Interfaces JPA + consultas JPQL
│       ├── security/
│       │   ├── jwt/                 # JwtTokenProvider
│       │   └── filter/              # JwtAuthenticationFilter
│       ├── service/
│       │   └── impl/                # Implementaciones de servicios
│       └── util/                    # DataInitializer y utilidades
│
└── consultas-medicas_frontend/
    └── src/
        ├── app/
        │   ├── auth/                # Módulo de autenticación (Login)
        │   ├── admin/               # Módulo Administrador
        │   │   ├── dashboard/
        │   │   ├── usuarios/
        │   │   ├── medicos/
        │   │   ├── pacientes/
        │   │   ├── citas/
        │   │   └── reportes/
        │   ├── recepcionista/       # Módulo Recepcionista
        │   │   ├── dashboard/
        │   │   ├── pacientes/
        │   │   ├── citas/
        │   │   ├── medicos/
        │   │   └── reportes/
        │   ├── shared/              # Componentes compartidos (navbar, sidebar, layout)
        │   └── core/
        │       ├── guards/          # AuthGuard, AdminGuard, RecepcionistaGuard
        │       ├── interceptors/    # JwtInterceptor, ErrorInterceptor
        │       ├── models/          # Interfaces TypeScript
        │       └── services/        # Servicios HTTP
        └── styles/                  # Archivos SCSS parciales (modo oscuro)
```

---

## 🗄 Diagrama Entidad-Relación (Base de Datos)

```mermaid
erDiagram
    USUARIOS {
        BIGINT id PK "AUTO_INCREMENT"
        VARCHAR username "UNIQUE NOT NULL"
        VARCHAR password "NOT NULL - BCrypt"
        VARCHAR nombre
        VARCHAR apellido
        VARCHAR email "UNIQUE"
        ENUM rol "ADMIN | RECEPCIONISTA"
        BOOLEAN activo "DEFAULT TRUE"
        DATETIME creado_en
    }

    MEDICOS {
        BIGINT id PK "AUTO_INCREMENT"
        VARCHAR nombre "NOT NULL"
        VARCHAR apellido "NOT NULL"
        VARCHAR especialidad "NOT NULL"
        VARCHAR colegiatura "UNIQUE"
        VARCHAR telefono
        VARCHAR email
        BOOLEAN activo "DEFAULT TRUE"
    }

    HORARIOS_MEDICO {
        BIGINT id PK "AUTO_INCREMENT"
        BIGINT medico_id FK
        ENUM dia_semana "LUNES|MARTES|MIERCOLES|JUEVES|VIERNES|SABADO"
        TIME hora_inicio "NOT NULL"
        TIME hora_fin "NOT NULL"
        BOOLEAN activo "DEFAULT TRUE"
    }

    PACIENTES {
        BIGINT id PK "AUTO_INCREMENT"
        VARCHAR dni "UNIQUE NOT NULL"
        VARCHAR nombre "NOT NULL"
        VARCHAR apellido "NOT NULL"
        DATE fecha_nacimiento
        VARCHAR telefono
        VARCHAR email
        VARCHAR direccion
        ENUM genero "MASCULINO | FEMENINO | OTRO"
        DATETIME creado_en
    }

    CITAS {
        BIGINT id PK "AUTO_INCREMENT"
        BIGINT paciente_id FK "NOT NULL"
        BIGINT medico_id FK "NOT NULL"
        BIGINT creado_por_id FK
        DATE fecha "NOT NULL"
        TIME hora "NOT NULL"
        ENUM estado "PROGRAMADA|CONFIRMADA|CANCELADA|COMPLETADA|REPROGRAMADA"
        VARCHAR motivo
        TEXT observaciones
        DATETIME creado_en
        DATETIME actualizado_en
    }

    MEDICOS ||--o{ HORARIOS_MEDICO : "tiene"
    MEDICOS ||--o{ CITAS : "atiende"
    PACIENTES ||--o{ CITAS : "tiene"
    USUARIOS ||--o{ CITAS : "registra"
```

---

## 🧩 Diagrama UML de Clases (Backend)

```mermaid
classDiagram
    direction TB

    class Usuario {
        -Long id
        -String username
        -String password
        -String nombre
        -String apellido
        -String email
        -RolEnum rol
        -Boolean activo
        -LocalDateTime creadoEn
        +getAuthorities() Collection
    }

    class Medico {
        -Long id
        -String nombre
        -String apellido
        -String especialidad
        -String colegiatura
        -String telefono
        -String email
        -Boolean activo
        -List~HorarioMedico~ horarios
    }

    class HorarioMedico {
        -Long id
        -Medico medico
        -DiaSemanaEnum diaSemana
        -LocalTime horaInicio
        -LocalTime horaFin
        -Boolean activo
    }

    class Paciente {
        -Long id
        -String dni
        -String nombre
        -String apellido
        -LocalDate fechaNacimiento
        -String telefono
        -String email
        -String direccion
        -GeneroEnum genero
        -LocalDateTime creadoEn
    }

    class Cita {
        -Long id
        -Paciente paciente
        -Medico medico
        -Usuario creadoPor
        -LocalDate fecha
        -LocalTime hora
        -EstadoCitaEnum estado
        -String motivo
        -String observaciones
        -LocalDateTime creadoEn
        -LocalDateTime actualizadoEn
    }

    class RolEnum {
        <<enumeration>>
        ADMIN
        RECEPCIONISTA
    }

    class EstadoCitaEnum {
        <<enumeration>>
        PROGRAMADA
        CONFIRMADA
        CANCELADA
        COMPLETADA
        REPROGRAMADA
    }

    class DiaSemanaEnum {
        <<enumeration>>
        LUNES
        MARTES
        MIERCOLES
        JUEVES
        VIERNES
        SABADO
    }

    class GeneroEnum {
        <<enumeration>>
        MASCULINO
        FEMENINO
        OTRO
    }

    class CitaService {
        <<interface>>
        +crearCita(CitaRequest) CitaResponse
        +editarCita(Long, CitaRequest) CitaResponse
        +cancelarCita(Long) CitaResponse
        +reprogramarCita(Long, CitaRequest) CitaResponse
        +eliminarCita(Long) void
        +listarTodas() List~CitaResponse~
        +listarPorMedico(Long) List~CitaResponse~
        +listarCitasHoy() List~CitaResponse~
        +buscarPorId(Long) CitaResponse
    }

    class CitaServiceImpl {
        -CitaRepository citaRepository
        -MedicoRepository medicoRepository
        -PacienteRepository pacienteRepository
        -UsuarioRepository usuarioRepository
        +crearCita(CitaRequest) CitaResponse
        +editarCita(Long, CitaRequest) CitaResponse
        +cancelarCita(Long) CitaResponse
        +reprogramarCita(Long, CitaRequest) CitaResponse
        -validarDisponibilidad(Long, LocalDate, LocalTime) void
        -validarHorarioMedico(Medico, LocalDate, LocalTime) void
    }

    class CitaRepository {
        <<interface>>
        +findCitaConflicto(Long, LocalDate, LocalTime) Optional~Cita~
        +findCitasDeHoy(LocalDate) List~Cita~
        +countCitasPorMedico(Long) Long
        +findHistorialPaciente(Long) List~Cita~
    }

    class CitaController {
        -CitaService citaService
        +listarTodas() ResponseEntity
        +listarHoy() ResponseEntity
        +listarPorMedico(Long) ResponseEntity
        +buscarPorId(Long) ResponseEntity
        +crearCita(CitaRequest) ResponseEntity
        +editarCita(Long, CitaRequest) ResponseEntity
        +cancelarCita(Long) ResponseEntity
        +reprogramarCita(Long, CitaRequest) ResponseEntity
        +eliminarCita(Long) ResponseEntity
    }

    class JwtTokenProvider {
        -String secretKey
        -long expiration
        +generateToken(UserDetails) String
        +validateToken(String) boolean
        +getUsernameFromToken(String) String
        +getExpirationFromToken(String) Date
    }

    class GlobalExceptionHandler {
        <<RestControllerAdvice>>
        +handleResourceNotFound(ResourceNotFoundException) ResponseEntity
        +handleConflictoHorario(ConflictoHorarioException) ResponseEntity
        +handleValidation(MethodArgumentNotValidException) ResponseEntity
        +handleGeneric(Exception) ResponseEntity
    }

    class ConflictoHorarioException {
        +ConflictoHorarioException(String message)
    }

    class ResourceNotFoundException {
        +ResourceNotFoundException(String message)
    }

    CitaServiceImpl ..|> CitaService
    CitaController --> CitaService
    CitaServiceImpl --> CitaRepository
    Cita --> Paciente
    Cita --> Medico
    Cita --> Usuario
    Cita --> EstadoCitaEnum
    Medico --> HorarioMedico
    HorarioMedico --> DiaSemanaEnum
    Usuario --> RolEnum
    Paciente --> GeneroEnum
    CitaServiceImpl --> ConflictoHorarioException
    GlobalExceptionHandler --> ResourceNotFoundException
    GlobalExceptionHandler --> ConflictoHorarioException
```

---

## 🏗 Diagrama de Arquitectura del Sistema

```mermaid
graph TB
    subgraph CLIENTE["🖥️ Cliente — Angular 19 (Puerto 4200)"]
        direction TB
        LOGIN["🔐 Login Component"]
        DASH_A["📊 Dashboard Admin"]
        DASH_R["📋 Dashboard Recepcionista"]
        MOD_U["👥 Módulo Usuarios"]
        MOD_M["👨‍⚕️ Módulo Médicos"]
        MOD_P["🧑 Módulo Pacientes"]
        MOD_C["📅 Módulo Citas"]
        MOD_RPT["📈 Módulo Reportes"]
        GUARDS["🛡️ Guards (Auth / Admin / Recepcionista)"]
        INTERCEP["⚡ JWT Interceptor"]
        SERVICES["🔧 Servicios HTTP (HttpClient)"]
    end

    subgraph BACKEND["☕ Backend — Spring Boot 4.1.0 (Puerto 8080)"]
        direction TB
        subgraph SECURITY["🔒 Capa de Seguridad"]
            SEC_FILTER["JwtAuthenticationFilter"]
            SEC_CONFIG["SecurityConfig"]
            JWT_PROV["JwtTokenProvider"]
        end
        subgraph CONTROLLERS["🎮 Controllers REST"]
            AUTH_C["AuthController /api/auth"]
            USR_C["UsuarioController /api/usuarios"]
            MED_C["MedicoController /api/medicos"]
            PAC_C["PacienteController /api/pacientes"]
            CIT_C["CitaController /api/citas"]
            DASH_C["DashboardController /api/dashboard"]
            RPT_C["ReporteController /api/reportes"]
        end
        subgraph SERVICES_B["⚙️ Capa de Servicios"]
            USR_S["UsuarioService"]
            MED_S["MedicoService"]
            PAC_S["PacienteService"]
            CIT_S["CitaService"]
            DASH_S["DashboardService"]
            RPT_S["ReporteService"]
        end
        subgraph REPOS["🗃️ Repositorios JPA"]
            USR_R["UsuarioRepository"]
            MED_R["MedicoRepository"]
            PAC_R["PacienteRepository"]
            CIT_R["CitaRepository + JPQL"]
            HOR_R["HorarioRepository"]
        end
        EXC["❌ GlobalExceptionHandler"]
    end

    subgraph DB["🗄️ Base de Datos — MySQL 8"]
        T_USR["tabla: usuarios"]
        T_MED["tabla: medicos"]
        T_HOR["tabla: horarios_medico"]
        T_PAC["tabla: pacientes"]
        T_CIT["tabla: citas"]
    end

    SERVICES -->|"HTTP + Bearer JWT"| SECURITY
    SECURITY --> CONTROLLERS
    CONTROLLERS --> SERVICES_B
    SERVICES_B --> REPOS
    REPOS -->|"JPA/Hibernate"| DB
    CONTROLLERS --> EXC
    GUARDS --> SERVICES
    INTERCEP --> SERVICES
```

---

## 🔐 Diagrama de Flujo de Autenticación

```mermaid
sequenceDiagram
    actor U as Usuario
    participant FE as Angular Frontend
    participant GUARD as AuthGuard
    participant INTERCEP as JwtInterceptor
    participant CTRL as AuthController
    participant SEC as SecurityConfig
    participant JWT as JwtTokenProvider
    participant DB as Base de Datos

    U->>FE: Ingresa usuario y contraseña
    FE->>CTRL: POST /api/auth/login {username, password}
    CTRL->>DB: Busca usuario por username
    DB-->>CTRL: Devuelve Usuario con BCrypt hash
    CTRL->>SEC: Verifica password con BCryptPasswordEncoder
    SEC-->>CTRL: Password válido ✓

    CTRL->>JWT: generateToken(userDetails)
    JWT-->>CTRL: token JWT firmado (24h)
    CTRL-->>FE: { token, username, rol, nombre }

    FE->>FE: Guarda token en localStorage
    FE->>FE: Decodifica token → obtiene rol

    alt rol == ADMIN
        FE->>U: Redirige a /admin/dashboard
    else rol == RECEPCIONISTA
        FE->>U: Redirige a /recepcionista/dashboard
    end

    Note over FE,CTRL: Requests posteriores con token

    U->>FE: Accede a una ruta protegida
    FE->>GUARD: canActivate()
    GUARD->>GUARD: Verifica token en localStorage
    alt Token válido y rol correcto
        GUARD-->>FE: true → permite acceso
        FE->>INTERCEP: Outgoing HTTP request
        INTERCEP->>INTERCEP: Agrega header Authorization: Bearer {token}
        INTERCEP->>CTRL: Request con JWT
        CTRL->>JWT: validateToken(token)
        JWT-->>CTRL: válido ✓
        CTRL-->>FE: 200 OK + datos
    else Token inválido o expirado
        GUARD-->>FE: false → redirige a /login
    end
```

---

## 📅 Diagrama de Flujo — Registro de Cita

```mermaid
flowchart TD
    A([🟢 Inicio: Registrar Cita]) --> B[Seleccionar Paciente]
    B --> C[Seleccionar Médico]
    C --> D[Cargar horarios del médico\nGET /api/medicos/:id/horarios]
    D --> E[Seleccionar Fecha\nsolo días disponibles del médico]
    E --> F[Seleccionar Hora\nsolo horas del horario del día]
    F --> G[Ingresar Motivo opcional]
    G --> H[Enviar formulario\nPOST /api/citas]

    H --> I{¿El médico tiene\ncita en esa hora?}

    I -->|SÍ — Conflicto| J[❌ ConflictoHorarioException 409\nSweetAlert2 error oscuro]
    J --> F

    I -->|NO — Sin conflicto| K{¿La hora está dentro\ndel horario del médico?}

    K -->|NO| L[❌ ValidationException 400\nHora fuera de horario]
    L --> F

    K -->|SÍ| M[✅ Cita guardada\nestado: PROGRAMADA]
    M --> N[Response 201 Created\nCitaResponse DTO]
    N --> O[SweetAlert2: Cita registrada exitosamente]
    O --> P([🔴 Fin])

    style A fill:#1c2333,color:#e6edf3,stroke:#2f81f7
    style P fill:#1c2333,color:#e6edf3,stroke:#f85149
    style J fill:#1c2333,color:#f85149,stroke:#f85149
    style L fill:#1c2333,color:#d29922,stroke:#d29922
    style M fill:#1c2333,color:#3fb950,stroke:#3fb950
```

---

## 🔑 Roles y Permisos

```mermaid
graph LR
    subgraph ADMIN["👑 ROL: ADMIN"]
        direction TB
        A1["✅ Gestión de Usuarios\nCrear · Editar · Desactivar · Eliminar"]
        A2["✅ Gestión de Médicos\nRegistrar · Editar · Eliminar · Horarios"]
        A3["✅ Gestión de Pacientes\nCrear · Editar · Eliminar · Historial"]
        A4["✅ Gestión de Citas\nCrear · Editar · Cancelar · Eliminar · Reprogramar"]
        A5["✅ Dashboard Completo\nTodas las métricas"]
        A6["✅ Reportes Avanzados\nMédicos más solicitados · Todos los reportes"]
        A7["✅ Configuración\nHorarios · Parámetros del sistema"]
    end

    subgraph RECEP["🖊️ ROL: RECEPCIONISTA"]
        direction TB
        R1["✅ Pacientes\nRegistrar · Editar · Buscar · Ver"]
        R2["✅ Citas\nRegistrar · Editar · Reprogramar · Cancelar · Ver"]
        R3["👁️ Médicos\nSolo ver · Ver horarios"]
        R4["📊 Reportes Básicos\nCitas por fecha · Pacientes registrados"]
        R5["❌ Sin acceso a Usuarios"]
        R6["❌ Sin eliminar registros"]
        R7["❌ Sin reportes avanzados"]
    end

    style A1 fill:#1c2333,color:#3fb950,stroke:#30363d
    style A2 fill:#1c2333,color:#3fb950,stroke:#30363d
    style A3 fill:#1c2333,color:#3fb950,stroke:#30363d
    style A4 fill:#1c2333,color:#3fb950,stroke:#30363d
    style A5 fill:#1c2333,color:#3fb950,stroke:#30363d
    style A6 fill:#1c2333,color:#3fb950,stroke:#30363d
    style A7 fill:#1c2333,color:#3fb950,stroke:#30363d
    style R1 fill:#1c2333,color:#3fb950,stroke:#30363d
    style R2 fill:#1c2333,color:#3fb950,stroke:#30363d
    style R3 fill:#1c2333,color:#d29922,stroke:#30363d
    style R4 fill:#1c2333,color:#d29922,stroke:#30363d
    style R5 fill:#1c2333,color:#f85149,stroke:#30363d
    style R6 fill:#1c2333,color:#f85149,stroke:#30363d
    style R7 fill:#1c2333,color:#f85149,stroke:#30363d
```

---

## 📅 Calendario de Citas en Dashboard

El dashboard incluye un calendario interactivo que muestra las citas programadas del mes, permitiendo:

- **Navegación por meses**: Botones anterior/siguiente para cambiar de mes
- **Indicadores visuales**: Puntos de color en los días con citas programadas
- **Día actual**: Resaltado visual para identificar el día actual
- **Clic en día**: Al hacer clic en un día con citas, se abre un modal con los detalles
- **Acceso**: Solo disponible para el rol ADMIN

### Características del calendario

| Característica | Descripción |
|---|---|
| Visualización | Mes actual por defecto |
| Citas por día | Punto indicator si hay citas |
| Modal de detalles | Muestra fecha, hora, paciente, médico, motivo y estado |
| Días de otros meses | Visualización diferenciada (gris) |

---

## 🌐 Endpoints REST API

### 🔐 Autenticación
| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `POST` | `/api/auth/login` | Público | Login — devuelve JWT + rol |

### 👥 Usuarios
| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `GET` | `/api/usuarios` | ADMIN | Listar todos los usuarios |
| `GET` | `/api/usuarios/{id}` | ADMIN | Ver usuario por ID |
| `POST` | `/api/usuarios` | ADMIN | Crear usuario |
| `PUT` | `/api/usuarios/{id}` | ADMIN | Editar usuario |
| `PUT` | `/api/usuarios/{id}/cambiar-password` | ADMIN | Cambiar contraseña |
| `PUT` | `/api/usuarios/{id}/desactivar` | ADMIN | Desactivar usuario |
| `DELETE` | `/api/usuarios/{id}` | ADMIN | Eliminar usuario |

### 👨‍⚕️ Médicos
| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `GET` | `/api/medicos` | ADMIN · RECEP | Listar médicos |
| `GET` | `/api/medicos/{id}` | ADMIN · RECEP | Ver médico |
| `GET` | `/api/medicos/{id}/horarios` | ADMIN · RECEP | Ver horarios del médico |
| `POST` | `/api/medicos` | ADMIN | Crear médico |
| `PUT` | `/api/medicos/{id}` | ADMIN | Editar médico |
| `DELETE` | `/api/medicos/{id}` | ADMIN | Eliminar médico |
| `POST` | `/api/medicos/{id}/horarios` | ADMIN | Asignar horario |
| `DELETE` | `/api/medicos/{id}/horarios/{horarioId}` | ADMIN | Eliminar horario |

### 🧑 Pacientes
| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `GET` | `/api/pacientes` | ADMIN · RECEP | Listar pacientes |
| `GET` | `/api/pacientes/{id}` | ADMIN · RECEP | Ver paciente |
| `GET` | `/api/pacientes/{id}/historial` | ADMIN · RECEP | Historial de citas |
| `GET` | `/api/pacientes/buscar?q=` | ADMIN · RECEP | Buscar por nombre o DNI |
| `POST` | `/api/pacientes` | ADMIN · RECEP | Crear paciente |
| `PUT` | `/api/pacientes/{id}` | ADMIN · RECEP | Editar paciente |
| `DELETE` | `/api/pacientes/{id}` | ADMIN | Eliminar paciente |

### 📅 Citas
| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `GET` | `/api/citas` | ADMIN · RECEP | Listar todas las citas |
| `GET` | `/api/citas/{id}` | ADMIN · RECEP | Ver cita |
| `GET` | `/api/citas/hoy` | ADMIN · RECEP | Citas del día actual |
| `GET` | `/api/citas/medico/{medicoId}` | ADMIN · RECEP | Citas por médico |
| `POST` | `/api/citas` | ADMIN · RECEP | Crear cita |
| `PUT` | `/api/citas/{id}` | ADMIN · RECEP | Editar cita |
| `PUT` | `/api/citas/{id}/cancelar` | ADMIN · RECEP | Cancelar cita |
| `PUT` | `/api/citas/{id}/reprogramar` | ADMIN · RECEP | Reprogramar cita |
| `DELETE` | `/api/citas/{id}` | ADMIN | Eliminar cita físicamente |

### 📊 Dashboard
| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `GET` | `/api/dashboard/stats` | ADMIN · RECEP | Estadísticas generales |

### 📈 Reportes
| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| `GET` | `/api/reportes/citas-por-medico` | ADMIN · RECEP | Citas agrupadas por médico |
| `GET` | `/api/reportes/pacientes-registrados` | ADMIN · RECEP | Listado de pacientes |
| `GET` | `/api/reportes/citas-por-fecha?desde=&hasta=` | ADMIN · RECEP | Citas en rango de fechas |
| `GET` | `/api/reportes/medicos-mas-solicitados` | ADMIN | Ranking de médicos |

---

## 🗄 Base de Datos

### Script de creación (generado automáticamente por Hibernate con `ddl-auto=update`)

```sql
-- Base de datos
CREATE DATABASE IF NOT EXISTS consultas_medicas_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE consultas_medicas_db;

-- Tabla usuarios
CREATE TABLE usuarios (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(50)  NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    nombre      VARCHAR(100),
    apellido    VARCHAR(100),
    email       VARCHAR(150) UNIQUE,
    rol         ENUM('ADMIN', 'RECEPCIONISTA') NOT NULL,
    activo      BOOLEAN DEFAULT TRUE,
    creado_en   DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Tabla médicos
CREATE TABLE medicos (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre       VARCHAR(100) NOT NULL,
    apellido     VARCHAR(100) NOT NULL,
    especialidad VARCHAR(150) NOT NULL,
    colegiatura  VARCHAR(50)  UNIQUE,
    telefono     VARCHAR(20),
    email        VARCHAR(150),
    activo       BOOLEAN DEFAULT TRUE
);

-- Tabla horarios_medico
CREATE TABLE horarios_medico (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    medico_id    BIGINT NOT NULL,
    dia_semana   ENUM('LUNES','MARTES','MIERCOLES','JUEVES','VIERNES','SABADO') NOT NULL,
    hora_inicio  TIME NOT NULL,
    hora_fin     TIME NOT NULL,
    activo       BOOLEAN DEFAULT TRUE,
    CONSTRAINT fk_horario_medico FOREIGN KEY (medico_id) REFERENCES medicos(id)
);

-- Tabla pacientes
CREATE TABLE pacientes (
    id                BIGINT AUTO_INCREMENT PRIMARY KEY,
    dni               VARCHAR(20)  NOT NULL UNIQUE,
    nombre            VARCHAR(100) NOT NULL,
    apellido          VARCHAR(100) NOT NULL,
    fecha_nacimiento  DATE,
    telefono          VARCHAR(20),
    email             VARCHAR(150),
    direccion         VARCHAR(255),
    genero            ENUM('MASCULINO','FEMENINO','OTRO'),
    creado_en         DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Tabla citas
CREATE TABLE citas (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    paciente_id     BIGINT NOT NULL,
    medico_id       BIGINT NOT NULL,
    creado_por_id   BIGINT,
    fecha           DATE NOT NULL,
    hora            TIME NOT NULL,
    estado          ENUM('PROGRAMADA','CONFIRMADA','CANCELADA','COMPLETADA','REPROGRAMADA') DEFAULT 'PROGRAMADA',
    motivo          VARCHAR(255),
    observaciones   TEXT,
    creado_en       DATETIME DEFAULT CURRENT_TIMESTAMP,
    actualizado_en  DATETIME ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_cita_paciente   FOREIGN KEY (paciente_id)   REFERENCES pacientes(id),
    CONSTRAINT fk_cita_medico     FOREIGN KEY (medico_id)     REFERENCES medicos(id),
    CONSTRAINT fk_cita_usuario    FOREIGN KEY (creado_por_id) REFERENCES usuarios(id),
    CONSTRAINT uq_medico_fecha_hora UNIQUE (medico_id, fecha, hora)
);
```

---

## 🚀 Instalación y Ejecución

### Requisitos previos

- Java 25
- Maven 3.x
- Node.js 20+
- MySQL 8.x
- Angular CLI 19

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/consultas-medicas.git
cd consultas-medicas
```

### 2. Configurar la base de datos

```bash
# Crear la base de datos en MySQL
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS consultas_medicas_db CHARACTER SET utf8mb4;"
```

Editar `consultas-medicas_backend/src/main/resources/application.properties`:
```properties
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_PASSWORD
```

### 3. Ejecutar el Backend

```bash
cd consultas-medicas_backend
mvn clean install
mvn spring-boot:run
```

El backend estará disponible en: `http://localhost:8080`

> Al iniciar por primera vez, el `DataInitializer` creará automáticamente los usuarios por defecto.

### 4. Ejecutar el Frontend

```bash
cd consultas-medicas_frontend
npm install
ng serve
```

El frontend estará disponible en: `http://localhost:4200`

---

## 🔑 Credenciales por Defecto

| Rol | Usuario | Contraseña | Acceso |
|---|---|---|---|
| Administrador | `admin` | `123456` | Acceso total al sistema |
| Recepcionista | `recepcion` | `123456` | Funcionalidades limitadas |

> ⚠️ Se recomienda cambiar las contraseñas por defecto antes de pasar a producción.

---

## ⚙️ Variables de Entorno

### Backend — `application.properties`

```properties
# Servidor
server.port=8080

# Base de datos
spring.datasource.url=jdbc:mysql://localhost:3307/consultas_medicas_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=root

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# JWT
jwt.secret=clave-secreta-super-segura-consultas-medicas-2026-sistema
jwt.expiration=86400000

# CORS
spring.mvc.cors.allowed-origins=http://localhost:4200
```

### Frontend — `environment.ts`

```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/api'
};
```

---

## 📌 Reglas de Negocio Importantes

1. **Conflicto de horario**: Un médico no puede tener dos citas el mismo día a la misma hora. El backend valida esto con una consulta JPQL antes de guardar y lanza `ConflictoHorarioException` (HTTP 409) si hay conflicto.

2. **Horarios fijos**: Los médicos tienen horarios asignados por día de semana (ej: Lunes de 08:00 a 13:00). Solo se pueden agendar citas dentro de ese rango.

3. **Cancelación lógica**: Las citas nunca se eliminan físicamente al cancelar — su estado cambia a `CANCELADA`, preservando el historial.

4. **Eliminación física de citas**: Solo el rol `ADMIN` puede eliminar una cita de la base de datos con `DELETE /api/citas/{id}`.

5. **Contraseñas**: Nunca se devuelven en ningún response del API. Se almacenan con BCrypt.

---

## 👨‍💻 Autor

**Sistema desarrollado para la asignatura de Desarrollo Web — UTP**
Universidad Tecnológica del Perú — Ingeniería de Sistemas e Informática

---

*Consultas medicas © 2026 — Spring Boot 4.1.0 + Angular 19*