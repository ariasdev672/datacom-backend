# DATACOM Backend - Guía de Onboarding

> **📅 Última actualización:** Diciembre 2024  
> **🎯 Tiempo objetivo de onboarding:** 2-3 días  
> **⚡ Quick setup:** < 30 minutos

---

## 📋 Índice

- [🎯 Overview del Proyecto](#-overview-del-proyecto)
- [⚙️ Configuración y Setup](#️-configuración-y-setup)
- [🏗️ Arquitectura Técnica](#️-arquitectura-técnica)
- [📱 Casos de Uso](#-casos-de-uso)
- [🔧 Servicios y APIs](#-servicios-y-apis)
- [🧪 Testing](#-testing)
- [🔄 Flujos de Desarrollo](#-flujos-de-desarrollo)
- [📖 Referencias Rápidas](#-referencias-rápidas)
- [📚 Recursos Adicionales](#-recursos-adicionales)

---

## 🎯 Overview del Proyecto

### Propósito y Objetivos

**DATACOM Backend** es un sistema de gestión comunitaria e indicadores de desarrollo social diseñado para organizaciones gubernamentales y ONGs en Colombia. El sistema centraliza la evaluación y seguimiento del desarrollo socioeconómico de comunidades mediante indicadores de calidad de vida (ICO).

### Dominio de Negocio

| **Área** | **Descripción** |
|----------|-----------------|
| **ICO (Índice de Calidad de Vida)** | Sistema de evaluación multidimensional para medir desarrollo comunitario |
| **JAC (Juntas de Acción Comunal)** | Gestión de organizaciones comunitarias y su estructura administrativa |
| **Órdenes de Suministro** | Sistema de procurement con flujos de aprobación multinivel |
| **Encuestas Sociales** | Recolección y análisis de datos socioeconómicos |
| **Gestión Territorial** | Administración de municipios, departamentos y comunidades |

### Stakeholders Principales

- **Entidades Gubernamentales**: Ministerios, alcaldías, secretarías de desarrollo social
- **ONGs**: Organizaciones como FODC, OCENSA, MINEROS
- **Comunidades**: JACs, organizaciones comunitarias locales
- **Auditores**: Supervisión de cumplimiento y transparencia

### Stack Tecnológico

```yaml
Backend Framework: Spring Boot 3.0
Language: Java 17
Database: MariaDB/MySQL
Authentication: JWT + Spring Security
Architecture: Clean Architecture + Multitenant
Build Tool: Gradle
Containerization: Docker
```

### Arquitectura de Alto Nivel

```mermaid
graph TB
    Client[Frontend/Mobile] --> Gateway[API Gateway]
    Gateway --> Auth[JWT Authentication]
    Gateway --> Tenant[Tenant Filter]
    Tenant --> API[REST Controllers]
    API --> UseCase[Use Cases Layer]
    UseCase --> Domain[Domain Models]
    UseCase --> Repository[Repository Interfaces]
    Repository --> JPA[JPA Adapters]
    JPA --> DB[(Multi-tenant Databases)]
    
    subgraph "Tenants"
        DB --> FODC[(tenant_fodc)]
        DB --> OCENSA[(tenant_ocensa)]
        DB --> MINEROS[(tenant_mineros)]
    end
```

---

## ⚙️ Configuración y Setup

### Prerrequisitos

| **Herramienta** | **Versión Mínima** | **Propósito** |
|-----------------|-------------------|---------------|
| Java JDK | 17+ | Runtime del backend |
| MariaDB/MySQL | 10.3+ | Base de datos |
| Docker | 20.0+ | Containerización |
| Git | 2.30+ | Control de versiones |
| IDE | IntelliJ/VSCode | Desarrollo |

### Instalación Paso a Paso

#### 1. Clonar el Repositorio
```bash
git clone [repository-url]
cd datacom-backend
```

#### 2. Configurar Base de Datos
```bash
# Opción A: Docker Compose (Recomendado)
docker-compose up -d mariadb

# Opción B: Instalación local de MariaDB
# Crear bases de datos para cada tenant
mysql -u root -p
CREATE DATABASE datacom_fodc;
CREATE DATABASE datacom_ocensa;
CREATE DATABASE datacom_mineros;
```

#### 3. Configurar Tenants
```bash
# Los archivos ya están configurados en allTenants/
ls allTenants/
# tenant_fodc.properties
# tenant_ocensa.properties  
# tenant_mineros.properties
# tenant_pruebas.properties
```

#### 4. Variables de Entorno
```bash
# .env (crear en root del proyecto)
export PORT=28181
export ACTIVE_PROFILE=dev
export JWT_SECRET=your-super-secret-key-here
export DB_HOST=localhost
export DB_PORT=3306
```

#### 5. Compilar y Ejecutar
```bash
# Compilar
./gradlew build

# Ejecutar
./gradlew bootRun

# O con Docker
docker-compose up --build
```

### Configuración del Entorno de Desarrollo

#### application.yml Personalizado
```yaml
# application-dev.yml (crear para desarrollo local)
spring:
  jpa:
    show-sql: true
    hibernate:
      ddl-auto: update
  profiles:
    active: dev

datacom:
  defaultTenant: tenant_fodc
  path-files-local: ./upload

logging:
  level:
    co.com.datacom: DEBUG
    org.springframework.security: DEBUG
```

#### Configuración IDE (IntelliJ)
1. **Import Project**: File → New → Project from Existing Sources
2. **JDK Setup**: Project Structure → Project → SDK: Java 17
3. **Run Configuration**: 
   - Main class: `co.com.datacom.DatacomApplication`
   - VM options: `-Dspring.profiles.active=dev`
   - Environment variables: Add las variables del .env

### Primeros Pasos

#### Verificar Instalación
```bash
# 1. Health check
curl http://localhost:28181/actuator/health

# 2. Test de autenticación
curl -X POST http://localhost:28181/login \
  -H "Content-Type: application/json" \
  -H "X-Tenantid: tenant_fodc" \
  -d '{"username":"admin","password":"admin"}'

# 3. Test de API
curl -H "Authorization: Bearer [TOKEN]" \
     -H "X-Tenantid: tenant_fodc" \
     http://localhost:28181/api/users/
```

---

## 🏗️ Arquitectura Técnica

### Diagrama de Arquitectura General

```mermaid
graph LR
    subgraph "Presentation Layer"
        Rest[REST Controllers]
        DTO[DTOs & Mappers]
    end
    
    subgraph "Application Layer"
        UC[Use Cases]
        Commands[Commands & Queries]
    end
    
    subgraph "Domain Layer"
        Models[Domain Models]
        Gateways[Gateway Interfaces]
        Rules[Business Rules]
    end
    
    subgraph "Infrastructure Layer"
        JPA[JPA Repositories]
        Security[Security Config]
        MultiTenant[Multi-tenant]
        Email[Email Gateway]
    end
    
    Rest --> UC
    UC --> Models
    UC --> Gateways
    JPA --> Gateways
    Security --> Rest
    MultiTenant --> JPA
```

### Componentes Principales

#### 1. **Capa de Presentación** (`infrastructure/entryPoint`)
- **REST Controllers**: Endpoints de API organizados por dominio
- **DTOs**: Objetos de transferencia de datos para requests/responses
- **Mappers**: Conversión entre DTOs y entidades de dominio
- **Validadores**: Validación de entrada y reglas de negocio

#### 2. **Capa de Aplicación** (`domain/usecase`)
- **Use Cases**: Lógica de aplicación específica por caso de uso
- **Commands**: Objetos que encapsulan operaciones de escritura
- **Queries**: Objetos que encapsulan operaciones de lectura

#### 3. **Capa de Dominio** (`domain/models`)
- **Entidades**: Modelos ricos en comportamiento del dominio
- **Value Objects**: Objetos inmutables con validaciones
- **Gateways**: Interfaces para servicios externos
- **Excepciones**: Manejo especializado de errores de negocio

#### 4. **Capa de Infraestructura** (`infrastructure`)
- **JPA Repositories**: Implementaciones de persistencia
- **Adapters**: Implementaciones de gateways externos
- **Configuraciones**: Security, multi-tenant, etc.

### Patrones de Diseño Implementados

| **Patrón** | **Implementación** | **Propósito** |
|------------|-------------------|---------------|
| **Clean Architecture** | Separación en capas | Independencia de frameworks |
| **Repository Pattern** | Gateway interfaces | Abstracción de persistencia |
| **Factory Pattern** | `SupplyOrderFactory` | Creación controlada de entidades |
| **Strategy Pattern** | Niveles de aprobación | Múltiples algoritmos de aprobación |
| **Builder Pattern** | DTOs y entidades | Construcción fluida de objetos |

### Flujo de Datos

```mermaid
sequenceDiagram
    participant C as Client
    participant Auth as JWT Filter
    participant Tenant as Tenant Filter
    participant Ctrl as Controller
    participant UC as Use Case
    participant Domain as Domain Model
    participant Repo as Repository
    participant DB as Database

    C->>Auth: Request + JWT Token
    Auth->>Tenant: Authenticated Request
    Tenant->>Ctrl: Request + Tenant Context
    Ctrl->>UC: Business Command
    UC->>Domain: Domain Operation
    UC->>Repo: Data Operation
    Repo->>DB: SQL Query
    DB-->>Repo: Result Set
    Repo-->>UC: Domain Objects
    UC-->>Ctrl: Use Case Result
    Ctrl-->>C: HTTP Response
```

### Configuración Multi-tenant

#### Contexto de Tenant
```java
// Configuración automática por header
@Component
public class TenantFilter implements Filter {
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) {
        HttpServletRequest req = (HttpServletRequest) request;
        String tenantName = req.getHeader("X-Tenantid");
        TenantContext.setCurrentTenant(tenantName);
        // ... continúa el flujo
    }
}
```

#### Routing de Base de Datos
```java
@Configuration
public class MultitenantConfiguration {
    @Bean
    public DataSource dataSource() {
        // Carga configuraciones dinámicamente desde allTenants/*.properties
        // Routing automático basado en TenantContext
    }
}
```

---

## 📱 Casos de Uso

### Casos de Uso Principales

#### 1. **Gestión de Órdenes de Suministro** 🛒

| **Actor** | **Objetivo** | **Precondiciones** |
|-----------|-------------|-------------------|
| Solicitante | Crear orden de suministro | Usuario autenticado, proyectos activos |
| Aprobador | Aprobar/rechazar orden | Rol de aprobación, orden pendiente |
| Administrador | Configurar niveles | Permisos de administración |

**Flujo Principal:**
1. Solicitante crea orden con detalles y proyectos
2. Sistema calcula nivel de aprobación por monto
3. Sistema asigna aprobadores según nivel
4. Aprobadores reciben notificación por email
5. Aprobadores aprueban/rechazan con comentarios
6. Sistema actualiza estado final

**Reglas de Negocio:**
- **Cuantía Simple Logística**: $0 - $5,694,000 → Líder aprueba
- **Cuantía Simple General**: $0 - $5,694,000 → Líder + Subdirector
- **Mínima Cuantía**: $5,694,000 - $21,352,500 → Subdirector + Admin

#### 2. **Evaluación ICO (Índice de Calidad de Vida)** 📊

| **Actor** | **Objetivo** | **Flujo** |
|-----------|-------------|-----------|
| Evaluador de Campo | Registrar encuesta comunitaria | Selecciona comunidad → Completa módulos → Envía |
| Analista | Generar reportes ICO | Filtra período → Selecciona indicadores → Exporta |
| Gerente | Supervisar progreso | Dashboard → Alertas → Acciones correctivas |

**Módulos de Evaluación:**
- Información General y Territorial
- Calidad de Vida y Vivienda
- Educación e Infraestructura
- Salud y Servicios Públicos
- Seguridad y Organizaciones
- Finanzas y Administración Pública

#### 3. **Administración de JACs** 🏛️

| **Proceso** | **Descripción** | **Entidades Involucradas** |
|-------------|-----------------|---------------------------|
| Registro JAC | Crear nueva Junta de Acción Comunal | JAC, Junta Directiva, Contratos |
| Gestión Proyectos | Administrar proyectos productivos | Proyectos, Participaciones, Habilidades |
| Seguimiento | Monitorear actividades y resultados | Reportes, Indicadores, Evaluaciones |

### Flujos de Trabajo del Usuario

#### Flujo: Crear Orden de Suministro

```mermaid
graph TD
    A[Iniciar Sesión] --> B{Tenant Válido?}
    B -->|No| A
    B -->|Sí| C[Navegar a Supply Orders]
    C --> D[Crear Nueva Orden]
    D --> E[Seleccionar Proyectos]
    E --> F[Agregar Detalles/Productos]
    F --> G[Calcular Total]
    G --> H{Monto Válido?}
    H -->|No| F
    H -->|Sí| I[Sistema Asigna Nivel]
    I --> J[Sistema Asigna Aprobadores]
    J --> K[Enviar para Aprobación]
    K --> L[Notificar Aprobadores]
    L --> M[Finalizar]
```

#### Flujo: Proceso de Aprobación

```mermaid
stateDiagram-v2
    [*] --> PendienteAprobacion: Orden Creada
    PendienteAprobacion --> EnRevision: Aprobador Asignado
    EnRevision --> Aprobada: Todos Aprueban
    EnRevision --> Rechazada: Alguno Rechaza
    EnRevision --> PendienteAprobacion: Solicitar Cambios
    Aprobada --> [*]
    Rechazada --> [*]
```

### Escenarios Edge Case Importantes

#### 1. **Órdenes con Múltiples Proyectos**
- Validación que suma de porcentajes = 100%
- Verificación de fechas de vigencia de proyectos
- Cálculo proporcional de montos por proyecto

#### 2. **Cambio de Nivel de Aprobación**
- Si se modifica el monto, recalcular nivel
- Reasignar aprobadores si cambia nivel
- Notificar a nuevos aprobadores

#### 3. **Tenants con Configuraciones Específicas**
- Niveles de aprobación personalizados por tenant
- Usuarios aprobadores específicos por organización
- Flujos de notificación diferenciados

---

## 🔧 Servicios y APIs

### Inventario Completo de Servicios

#### **Autenticación y Usuarios**
```http
POST /login                          # Autenticación JWT
GET  /api/users/                     # Listar usuarios
GET  /usuario/{id}                   # Usuario específico
POST /usuario/                       # Crear usuario
```

#### **Órdenes de Suministro (Supply Orders)**
```http
PUT  /api/supply-order/{id}          # Crear/actualizar orden
GET  /api/supply-order/owner/{id}    # Órdenes por propietario
GET  /api/supply-order/approver/{id} # Órdenes pendientes de aprobación
POST /api/supply-order/{id}/approve  # Aprobar orden
POST /api/supply-order/{id}/reject   # Rechazar orden
```

#### **Configuración de Aprobaciones**
```http
GET  /api/supply-order/approval-config/levels              # Niveles disponibles
GET  /api/supply-order/approval-config/user/{id}/level/{level} # Aprobadores por nivel
```

#### **Gestión Comunitaria**
```http
# JACs (Juntas de Acción Comunal)
GET  /jac/                           # Listar JACs con filtros
GET  /jac/{id}                       # JAC específica
POST /jac/                           # Crear JAC

# Comunidades
GET  /comunidad/paginados            # Comunidades paginadas
GET  /comunidad/encuestas            # Encuestas por comunidad
POST /comunidad/                     # Crear comunidad

# Encuestas
GET  /encuesta/                      # Listar encuestas
GET  /encuesta/total-encuestas-modulos # Estadísticas por módulo
POST /encuesta/                      # Crear encuesta
```

#### **Gestión Territorial**
```http
# Departamentos y Municipios
GET  /departamento/                  # Listar departamentos
GET  /departamento/{id}/municipios   # Municipios por departamento
GET  /parametro/                     # Parámetros de configuración
```

#### **Módulos de Evaluación ICO**
```http
# Información General
POST /informacion_general/           # Información territorial
POST /infraestructura-publica/      # Infraestructura pública
POST /infrasalud/                    # Infraestructura de salud

# Calidad de Vida
POST /vivienda/                      # Información de vivienda
POST /servicio/                      # Cobertura en servicios

# Indicadores
POST /indicador/                     # Indicadores de gestión
GET  /indicador/                     # Consultar indicadores
```

### Endpoints y Contratos de API

#### Ejemplo: Crear Orden de Suministro

**Request:**
```http
PUT /api/supply-order/12345
Content-Type: application/json
X-Tenantid: tenant_fodc
Authorization: Bearer eyJ0eXAiOiJKV1QiLCJhbGc...

{
  "id": "12345",
  "description": "Compra de equipos de cómputo",
  "subdireccion": "Subdirección de Tecnología",
  "approvalLevel": "CUANTIA_SIMPLE_GENERAL",
  "ownerUserId": "user123",
  "notes": "Equipos para laboratorio de innovación",
  "shippingAddress": {
    "address": "Cra 7 # 26-20",
    "contact": "Juan Pérez",
    "cellphone": "3001234567",
    "deliveryDate": "2024-02-15T00:00:00Z"
  },
  "details": [
    {
      "productName": "Laptop Dell Inspiron 15",
      "quantity": 10,
      "unit": "unidad",
      "unitPrice": 2500000
    }
  ],
  "projects": [
    {
      "projectId": "proj-001",
      "percentage": 100.0
    }
  ],
  "approvers": [
    {
      "userId": "leader123",
      "email": "leader@fodc.org",
      "userPosition": "LIDER"
    },
    {
      "userId": "subdirector456", 
      "email": "subdirector@fodc.org",
      "userPosition": "SUBDIRECTOR_A_CARGO"
    }
  ]
}
```

**Response:**
```http
HTTP/1.1 200 OK
Content-Type: application/json

{
  "timeStamp": "2024-01-15T10:30:45.123Z",
  "message": "Solicitud registrada con éxito!",
  "status": "OK",
  "statusCode": 200
}
```

#### Ejemplo: Obtener Niveles de Aprobación

**Request:**
```http
GET /api/supply-order/approval-config/levels
X-Tenantid: tenant_fodc
Authorization: Bearer eyJ0eXAiOiJKV1QiLCJhbGc...
```

**Response:**
```json
{
  "success": true,
  "message": "Niveles de aprobación obtenidos exitosamente",
  "data": [
    {
      "code": "CUANTIA_SIMPLE_LOGISTICA",
      "description": "Cuantía Simple Logística",
      "minAmount": 0,
      "maxAmount": 5694000,
      "voBoRole": "LIDER",
      "decisionRole": "LIDER"
    },
    {
      "code": "CUANTIA_SIMPLE_GENERAL", 
      "description": "Cuantía Simple General",
      "minAmount": 0,
      "maxAmount": 5694000,
      "voBoRole": "LIDER",
      "decisionRole": "SUBDIRECTOR_A_CARGO"
    },
    {
      "code": "MINIMA_CUANTIA",
      "description": "Mínima Cuantía", 
      "minAmount": 5694000,
      "maxAmount": 21352500,
      "voBoRole": "SUBDIRECTOR_A_CARGO",
      "decisionRole": "SUBDIRECTOR_ADMINISTRATIVO"
    }
  ]
}
```

### Dependencias entre Servicios

```mermaid
graph LR
    Auth[Authentication Service] --> |JWT Token| All[Todos los Servicios]
    
    SupplyOrder[Supply Order Service] --> User[User Service]
    SupplyOrder --> Project[Project Service] 
    SupplyOrder --> Email[Email Service]
    
    Encuesta[Survey Service] --> Comunidad[Community Service]
    Encuesta --> JAC[JAC Service]
    
    Comunidad --> Municipio[Municipality Service]
    Municipio --> Departamento[Department Service]
    
    All --> Tenant[Tenant Context]
```

### Documentación de Integración

#### Headers Requeridos
```http
# Obligatorios en todas las requests
X-Tenantid: tenant_fodc               # Identificador del tenant
Authorization: Bearer <JWT_TOKEN>     # Token de autenticación
Content-Type: application/json        # Para requests con body
```

#### Códigos de Estado HTTP
| **Código** | **Significado** | **Cuándo se usa** |
|------------|-----------------|-------------------|
| 200 | OK | Operación exitosa |
| 201 | Created | Recurso creado exitosamente |
| 400 | Bad Request | Datos de entrada inválidos |
| 401 | Unauthorized | Token inválido o ausente |
| 403 | Forbidden | Permisos insuficientes |
| 404 | Not Found | Recurso no encontrado |
| 500 | Internal Server Error | Error interno del servidor |

---

## 🧪 Testing

### Estructura de Tests

```
src/test/java/co/com/datacom/
├── DatacomApplicationTests.java     # Test de contexto Spring Boot
└── [Estructura a expandir]          # Tests unitarios e integración
```

### Estado Actual de Testing

⚠️ **Estado**: Configuración básica implementada
- ✅ Test de contexto Spring Boot funcional
- ❌ Tests unitarios por implementar
- ❌ Tests de integración por implementar
- ❌ Tests de controladores por implementar

### Estrategia de Testing Recomendada

#### 1. **Tests Unitarios** (Target: 80% cobertura)

```java
// Ejemplo: Test de Use Case
@ExtendWith(MockitoExtension.class)
class CreateSupplyOrderUseCaseTest {
    
    @Mock
    private SupplyOrderRepository repository;
    
    @Mock 
    private ProjectRepository projectRepository;
    
    @Mock
    private EmailGateway emailGateway;
    
    @InjectMocks
    private CreateSupplyOrderUseCase useCase;
    
    @Test
    @DisplayName("Debe crear orden de suministro exitosamente")
    void shouldCreateSupplyOrderSuccessfully() {
        // Given
        SupplyOrder order = SupplyOrderTestData.validOrder();
        when(projectRepository.findById(any())).thenReturn(Optional.of(project));
        
        // When
        useCase.create(order);
        
        // Then
        verify(repository).createSupplyOrder(order);
        verify(emailGateway).sendEmail(anyList(), anyString(), anyString());
    }
}
```

#### 2. **Tests de Integración**

```java
// Ejemplo: Test de Controller con seguridad
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigTestDatabase(replace = AutoConfigTestDatabase.Replace.NONE)
@TestPropertySource(locations = "classpath:application-test.properties")
class SupplyOrderControllerIntegrationTest {
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    @Autowired
    private JwtTokenProvider tokenProvider;
    
    @Test
    void shouldCreateSupplyOrderWithValidAuth() {
        // Given
        String token = generateValidToken();
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.set("X-Tenantid", "tenant_test");
        
        // When & Then
        ResponseEntity<String> response = restTemplate.exchange(
            "/api/supply-order/123",
            HttpMethod.PUT,
            new HttpEntity<>(validRequest, headers),
            String.class
        );
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }
}
```

#### 3. **Tests de Base de Datos**

```java
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class SupplyOrderDataRepositoryTest {
    
    @Autowired
    private TestEntityManager entityManager;
    
    @Autowired  
    private SupplyOrderDataRepository repository;
    
    @Test
    void shouldFindOrdersByOwnerUserId() {
        // Given
        SupplyOrderData order = createTestOrder();
        entityManager.persistAndFlush(order);
        
        // When
        List<SupplyOrderData> found = repository.findByOwnerUserId("user123");
        
        // Then
        assertThat(found).hasSize(1);
        assertThat(found.get(0).getOwnerUserId()).isEqualTo("user123");
    }
}
```

### Cómo Ejecutar Tests

```bash
# Ejecutar todos los tests
./gradlew test

# Ejecutar tests específicos
./gradlew test --tests "*SupplyOrder*"

# Ejecutar con cobertura
./gradlew test jacocoTestReport

# Ver reporte de cobertura
open build/reports/jacoco/test/html/index.html
```

### Configuración de Testing

#### application-test.properties
```properties
# Base de datos en memoria para tests
spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driver-class-name=org.h2.Driver
spring.jpa.hibernate.ddl-auto=create-drop

# Desactivar configuraciones innecesarias
spring.liquibase.enabled=false
datacom.defaultTenant=tenant_test

# Configuración de JWT para tests
jwt.secret=test-secret-key
jwt.expiration=3600000
```

### Test Data Builders

```java
// Utility para crear datos de prueba
public class SupplyOrderTestData {
    
    public static SupplyOrder validOrder() {
        return SupplyOrder.builder()
            .id("test-order-123")
            .description("Test Order")
            .approvalLevel(ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA)
            .ownerUserId("test-user")
            .details(List.of(validDetail()))
            .projects(List.of(validProject()))
            .approvers(List.of(validApprover()))
            .shippingAddress(validShippingAddress())
            .build();
    }
    
    public static SupplyOrderDetail validDetail() {
        return SupplyOrderDetail.builder()
            .productName("Test Product")
            .quantity(1)
            .unit("unidad")
            .unitPrice(new BigDecimal("1000000"))
            .build();
    }
}
```

---

## 🔄 Flujos de Desarrollo

### Git Workflow Utilizado

#### Estrategia de Branching

```mermaid
gitgraph
    commit id: "Initial commit"
    branch develop
    checkout develop
    commit id: "Setup base"
    
    branch feature/supply-order-approval
    checkout feature/supply-order-approval
    commit id: "Add approval levels"
    commit id: "Implement use cases"
    commit id: "Add tests"
    
    checkout develop
    merge feature/supply-order-approval
    
    branch release/v1.0.0
    checkout release/v1.0.0
    commit id: "Version bump"
    commit id: "Bug fixes"
    
    checkout main
    merge release/v1.0.0
    tag: "v1.0.0"
```

#### Convenciones de Naming

| **Tipo** | **Formato** | **Ejemplo** |
|----------|-------------|-------------|
| Feature | `feature/description` | `feature/supply-order-levels` |
| Bugfix | `bugfix/issue-description` | `bugfix/jwt-token-validation` |
| Hotfix | `hotfix/critical-issue` | `hotfix/security-vulnerability` |
| Release | `release/version` | `release/v1.2.0` |

### Proceso de Code Review

#### Checklist de Pull Request

```markdown
## 📋 Pull Request Checklist

### ✅ Funcionalidad
- [ ] Los cambios cumplen con los requirements
- [ ] Se han agregado tests para la nueva funcionalidad
- [ ] Los tests existentes siguen pasando
- [ ] No hay regresiones en funcionalidad existente

### 🏗️ Arquitectura
- [ ] Los cambios siguen el patrón Clean Architecture
- [ ] Las responsabilidades están bien separadas
- [ ] No hay violaciones de dependencias entre capas

### 🔒 Seguridad
- [ ] No se exponen datos sensibles
- [ ] Las validaciones de entrada están implementadas
- [ ] Se mantiene el contexto multitenant

### 📚 Documentación
- [ ] Se actualizó la documentación si es necesario
- [ ] Los comentarios en código son claros y útiles
- [ ] Se documentaron decisiones arquitectónicas

### 🎯 Calidad
- [ ] El código sigue las convenciones del proyecto
- [ ] No hay code smells evidentes
- [ ] La cobertura de tests es adecuada
```

#### Reviewers Requeridos
- **Arquitectura**: Senior Developer
- **Seguridad**: Security Lead
- **Negocio**: Product Owner
- **QA**: Tester líder

### Pipeline de CI/CD

#### Estructura de Pipeline

```yaml
# .github/workflows/ci.yml (ejemplo)
name: CI/CD Pipeline

on:
  push:
    branches: [ main, develop ]
  pull_request:
    branches: [ main, develop ]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
    - uses: actions/checkout@v3
    - name: Set up JDK 17
      uses: actions/setup-java@v3
      with:
        java-version: '17'
        distribution: 'temurin'
    
    - name: Cache Gradle packages
      uses: actions/cache@v3
      with:
        path: ~/.gradle/caches
        key: ${{ runner.os }}-gradle-${{ hashFiles('**/*.gradle') }}
    
    - name: Run tests
      run: ./gradlew test
    
    - name: Generate test report
      run: ./gradlew jacocoTestReport
    
    - name: Upload coverage to Codecov
      uses: codecov/codecov-action@v3

  build:
    needs: test
    runs-on: ubuntu-latest
    steps:
    - name: Build application
      run: ./gradlew build
    
    - name: Build Docker image
      run: docker build -t datacom-api:${{ github.sha }} .
```

### Estrategias de Deployment

#### Ambientes

| **Ambiente** | **Branch** | **Deploy Trigger** | **Database** |
|--------------|------------|-------------------|--------------|
| **Development** | `develop` | Auto on push | H2/Test DB |
| **Staging** | `release/*` | Manual approval | Staging DB |
| **Production** | `main` | Manual approval | Production DB |

#### Configuración por Ambiente

```yaml
# docker-compose.staging.yml
version: '3.8'
services:
  datacom-api:
    image: datacom-api:staging
    environment:
      - SPRING_PROFILES_ACTIVE=staging
      - DB_HOST=staging-db.internal
      - JWT_SECRET=${STAGING_JWT_SECRET}
    ports:
      - "8080:28181"
    depends_on:
      - mariadb-staging

# docker-compose.prod.yml  
version: '3.8'
services:
  datacom-api:
    image: datacom-api:latest
    environment:
      - SPRING_PROFILES_ACTIVE=prod
      - DB_HOST=prod-db.internal
      - JWT_SECRET=${PROD_JWT_SECRET}
    ports:
      - "80:28181"
    restart: always
```

### Versionado Semántico

#### Estrategia de Versiones
- **MAJOR.MINOR.PATCH** (ej: 1.2.3)
- **MAJOR**: Cambios incompatibles en API
- **MINOR**: Nueva funcionalidad compatible
- **PATCH**: Bug fixes compatibles

#### Release Notes Template
```markdown
## [1.2.0] - 2024-01-15

### ✨ Added
- Niveles de aprobación configurables para órdenes de suministro
- API endpoints para gestión de aprobadores
- Notificaciones por email automáticas

### 🔧 Changed  
- Mejorado el cálculo de totales en órdenes de suministro
- Actualizada la validación de proyectos

### 🐛 Fixed
- Corrección en filtro de tenant para requests sin autenticación
- Fix en cálculo de porcentajes de proyectos

### 🔒 Security
- Implementada validación adicional en endpoints de aprobación
```

---

## 📖 Referencias Rápidas

### Comandos Más Utilizados

```bash
# 🔨 Desarrollo
./gradlew bootRun                    # Ejecutar aplicación
./gradlew build                      # Compilar proyecto
./gradlew clean build               # Compilación limpia
./gradlew test                      # Ejecutar tests

# 🐳 Docker
docker-compose up -d                # Levantar servicios
docker-compose down                 # Detener servicios
docker-compose logs -f datacom-app  # Ver logs
docker-compose restart datacom-app  # Reiniciar app

# 🔧 Base de Datos
mysql -u root -p -h localhost -P 3308  # Conectar a MariaDB
docker exec -it mariadb mysql -u root -p  # Conectar vía Docker

# 📊 Monitoreo
curl http://localhost:28181/actuator/health  # Health check
curl http://localhost:28181/actuator/info    # Info de aplicación
tail -f logs/datacom.log                     # Ver logs en tiempo real
```

### Troubleshooting Común

#### 🚨 **Error: "Cannot connect to database"**

**Síntomas:**
```
Could not create connection to database server. Attempted reconnect 3 times.
```

**Solución:**
```bash
# 1. Verificar que MariaDB esté corriendo
docker ps | grep mariadb

# 2. Verificar configuración de tenant
cat allTenants/tenant_fodc.properties

# 3. Probar conexión manual
mysql -h localhost -P 3308 -u root -p

# 4. Recrear contenedor si es necesario
docker-compose down
docker-compose up -d mariadb
```

#### 🚨 **Error: "JWT token is invalid"**

**Síntomas:**
```json
{
  "Error": "JWT signature does not match locally computed signature",
  "message": "El token es inválido!"
}
```

**Solución:**
```bash
# 1. Verificar que el token no haya expirado
# Los tokens expiran en 1 hora por defecto

# 2. Generar nuevo token
curl -X POST http://localhost:28181/login \
  -H "Content-Type: application/json" \
  -H "X-Tenantid: tenant_fodc" \
  -d '{"username":"admin","password":"admin"}'

# 3. Verificar configuración de secret
echo $JWT_SECRET
```

#### 🚨 **Error: "Tenant context not found"**

**Síntomas:**
```
java.lang.NullPointerException: Cannot invoke "String.equals(Object)" because "tenantName" is null
```

**Solución:**
```bash
# 1. Verificar header X-Tenantid en requests
curl -H "X-Tenantid: tenant_fodc" http://localhost:28181/api/users/

# 2. Verificar configuración de tenant
ls allTenants/
cat allTenants/tenant_fodc.properties

# 3. Verificar filtro de tenant en logs
grep "TenantFilter" logs/datacom.log
```

#### 🚨 **Error: "Port 28181 already in use"**

**Solución:**
```bash
# 1. Encontrar proceso usando el puerto
lsof -i :28181
netstat -tulpn | grep 28181

# 2. Terminar proceso
kill -9 <PID>

# 3. O cambiar puerto en application.yml
server.port: 28182
```

### Variables de Entorno Importantes

```bash
# 🔧 Configuración de Base de Datos
DB_HOST=localhost                    # Host de base de datos
DB_PORT=3308                        # Puerto de MariaDB
DB_USERNAME=root                    # Usuario de DB
DB_PASSWORD=Sonedin                 # Password de DB

# 🔐 Seguridad
JWT_SECRET=your-super-secret-key    # Clave para firmar JWT tokens
JWT_EXPIRATION=3600000             # Expiración en milisegundos (1 hora)

# 🏢 Configuración de Tenant
DEFAULT_TENANT=tenant_fodc         # Tenant por defecto
TENANT_CONFIG_PATH=./allTenants    # Ruta de configuración de tenants

# 📁 Archivos
UPLOAD_PATH=/app/upload            # Ruta para archivos subidos
TEMP_PATH=/tmp/datacom            # Ruta temporal

# 📧 Email (si se configura)
SMTP_HOST=smtp.gmail.com           # Servidor SMTP
SMTP_PORT=587                      # Puerto SMTP
SMTP_USERNAME=your-email@gmail.com # Email de envío
SMTP_PASSWORD=your-app-password    # Password de aplicación
```

### Endpoints de Desarrollo

```bash
# 🔍 Health Checks
GET /actuator/health               # Estado general
GET /actuator/info                 # Información de build
GET /actuator/env                  # Variables de entorno
GET /actuator/metrics              # Métricas de aplicación

# 🔐 Autenticación
POST /login                        # Obtener token JWT
Body: {"username":"admin","password":"admin"}
Headers: X-Tenantid: tenant_fodc

# 👥 Usuarios
GET /api/users/                    # Listar todos los usuarios
GET /usuario/{id}                  # Usuario específico

# 📦 Supply Orders (Ejemplo rápido)
PUT /api/supply-order/test-123     # Crear orden de prueba
GET /api/supply-order/owner/user123 # Ver órdenes por usuario
```

### Logs y Monitoreo

```bash
# 📋 Ubicaciones de Logs
./logs/datacom.log                 # Log principal de aplicación
./logs/datacom-error.log           # Logs de errores únicamente
docker logs datacom_app_1          # Logs del contenedor Docker

# 🔍 Filtrar Logs
grep "ERROR" logs/datacom.log      # Solo errores
grep "SupplyOrder" logs/datacom.log # Logs de órdenes de suministro
tail -f logs/datacom.log | grep JWT # Seguir logs de autenticación

# 📊 Métricas útiles
curl http://localhost:28181/actuator/metrics/jvm.memory.used
curl http://localhost:28181/actuator/metrics/http.server.requests
curl http://localhost:28181/actuator/metrics/jdbc.connections.active
```

---

## 📚 Recursos Adicionales

### Documentación Técnica

#### **Spring Boot & Frameworks**
- [Spring Boot 3.0 Documentation](https://docs.spring.io/spring-boot/docs/3.0.x/reference/html/)
- [Spring Security Reference](https://docs.spring.io/spring-security/reference/)
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [JWT.io - Token Debugger](https://jwt.io/)

#### **Architecture & Patterns**
- [Clean Architecture - Uncle Bob](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [Hexagonal Architecture Guide](https://alistair.cockburn.us/hexagonal-architecture/)
- [Domain-Driven Design Reference](https://domainlanguage.com/ddd/reference/)

#### **Database & Multi-tenancy**
- [MariaDB Documentation](https://mariadb.com/kb/en/documentation/)
- [Multi-tenant Applications with Spring Boot](https://spring.io/blog/2020/09/28/multi-tenant-applications-with-spring-boot)
- [JPA Best Practices](https://vladmihalcea.com/jpa-hibernate-best-practices/)

### Herramientas de Desarrollo

#### **IDEs y Extensiones**
- **IntelliJ IDEA**: Plugin Spring Boot, Database Navigator
- **VS Code**: Spring Boot Extension Pack, Java Extension Pack
- **Database Tools**: DBeaver, MySQL Workbench, phpMyAdmin

#### **Testing & Quality**
- **SonarQube**: Análisis de calidad de código
- **JaCoCo**: Cobertura de tests
- **Postman/Insomnia**: Testing de APIs
- **Test Containers**: Testing de integración con DB real

#### **DevOps & Monitoring**
- **Docker**: Containerización y orchestración local
- **Prometheus + Grafana**: Métricas y dashboards
- **ELK Stack**: Centralized logging
- **Jenkins/GitHub Actions**: CI/CD pipelines

### Contactos y Soporte

#### **Team Contacts**

| **Rol** | **Responsabilidad** | **Contacto** |
|---------|-------------------|--------------|
| **Tech Lead** | Arquitectura y decisiones técnicas | tech-lead@datacom.com |
| **Backend Team** | Desarrollo y mantenimiento | backend-team@datacom.com |
| **DevOps** | Infraestructura y deployments | devops@datacom.com |
| **QA Lead** | Testing y quality assurance | qa-team@datacom.com |
| **Product Owner** | Requirements y prioridades | product@datacom.com |

#### **Recursos Internos**
- **Wiki Técnico**: `http://internal-wiki.datacom.com/backend`
- **Issue Tracker**: `http://jira.datacom.com/projects/DATACOM`
- **Code Repository**: `http://git.datacom.com/datacom-backend`
- **Deployment Dashboard**: `http://jenkins.datacom.com/datacom-backend`

### Glosario de Términos del Proyecto

| **Término** | **Definición** |
|-------------|-----------------|
| **ICO** | Índice de Calidad de Vida - Métrica multidimensional para evaluar desarrollo comunitario |
| **JAC** | Junta de Acción Comunal - Organización comunitaria de base en Colombia |
| **Tenant** | Organización cliente que usa el sistema (ej: FODC, OCENSA, MINEROS) |
| **Supply Order** | Orden de Suministro - Solicitud de compra con flujo de aprobación |
| **VoBo** | Visto Bueno - Aprobación inicial en el flujo de autorización |
| **Aprobador** | Usuario con permisos para aprobar órdenes según su rol organizacional |
| **Cuantía** | Clasificación de órdenes por rango de monto para determinar nivel de aprobación |

### Roadmap y Próximas Funcionalidades

#### **Q1 2024**
- ✅ Implementación de niveles de aprobación configurables
- ✅ API de configuración de aprobadores
- 🔄 Suite completa de tests unitarios
- 📋 Dashboard de métricas y KPIs

#### **Q2 2024**
- 📋 Workflow engine para flujos complejos
- 📋 Integración con sistemas de contabilidad
- 📋 API de reportes avanzados
- 📋 Mobile API optimization

#### **Q3 2024**
- 📋 Machine learning para detección de anomalías
- 📋 Sistema de notificaciones en tiempo real
- 📋 Módulo de gestión documental
- 📋 API Gateway implementation

---

## 🎊 ¡Bienvenido al equipo!

Has completado el onboarding de **DATACOM Backend**. Este documento será tu compañero durante el desarrollo. Recuerda:

### ✅ **Checklist de Onboarding Completado**

- [ ] ✅ Entorno de desarrollo configurado y funcionando
- [ ] ✅ Primera autenticación exitosa con JWT
- [ ] ✅ Test de creación de orden de suministro realizado
- [ ] ✅ Comprensión de la arquitectura multitenant
- [ ] ✅ Ejecutión exitosa de tests básicos
- [ ] ✅ Revisión completa de esta documentación

### 🚀 **Próximos Pasos Sugeridos**

1. **Familiarízate con el dominio**: Explora las entidades JAC, ICO, y Supply Orders
2. **Contribuye con tests**: Añade tests unitarios para los módulos que vayas tocando
3. **Revisa el código**: Estudia los Use Cases más complejos como `CreateSupplyOrderUseCase`
4. **Conecta con el equipo**: Participa en daily standups y retrospectivas

### 💡 **Recuerda**

- **Pregunta siempre**: Mejor preguntar que asumir
- **Documenta decisiones**: Actualiza esta guía con nuevos aprendizajes
- **Sigue las convenciones**: El código debe ser consistente y mantenible
- **Prioriza la calidad**: Tests primero, optimizaciones después

¡Estamos emocionados de tenerte en el equipo y esperamos tus contribuciones! 🎉

---

*📅 Documento actualizado: Diciembre 2024*  
*👨‍💻 Mantenido por: DATACOM Backend Team* 