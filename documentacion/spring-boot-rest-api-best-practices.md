# Guía de Mejores Prácticas para APIs REST con Spring Boot

## Tabla de Contenidos
1. [Arquitectura y Diseño](#arquitectura-y-diseño)
2. [Configuración y Setup](#configuración-y-setup)
3. [Desarrollo de Controladores](#desarrollo-de-controladores)
4. [Manejo de Datos](#manejo-de-datos)
5. [Gestión de Errores](#gestión-de-errores)
6. [Seguridad](#seguridad)
7. [Testing](#testing)
8. [Performance y Escalabilidad](#performance-y-escalabilidad)
9. [Documentación](#documentación)
10. [Monitoreo y Observabilidad](#monitoreo-y-observabilidad)

---

## Arquitectura y Diseño

### Principios REST y su Implementación

#### Principios Fundamentales
REST (Representational State Transfer) se basa en principios arquitectónicos que deben respetarse para crear APIs coherentes y mantenibles:

**1. Recursos como Sustantivos**
```java
// ✅ Correcto - Usar sustantivos
@RequestMapping("/api/v1/users")
@RequestMapping("/api/v1/orders")

// ❌ Incorrecto - Usar verbos
@RequestMapping("/api/v1/getUsers")
@RequestMapping("/api/v1/createOrder")
```

**2. Métodos HTTP Semánticamente Correctos**
```java
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    
    @GetMapping // Obtener lista de usuarios
    public ResponseEntity<List<UserDTO>> getUsers() { }
    
    @GetMapping("/{id}") // Obtener usuario específico
    public ResponseEntity<UserDTO> getUser(@PathVariable Long id) { }
    
    @PostMapping // Crear nuevo usuario
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO user) { }
    
    @PutMapping("/{id}") // Actualizar usuario completo
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id, @RequestBody UserDTO user) { }
    
    @PatchMapping("/{id}") // Actualización parcial
    public ResponseEntity<UserDTO> patchUser(@PathVariable Long id, @RequestBody UserPatchDTO patch) { }
    
    @DeleteMapping("/{id}") // Eliminar usuario
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) { }
}
```

**Justificación**: Esta aproximación garantiza que la API sea intuitiva y predecible, siguiendo las convenciones REST estándar que facilitan la integración por parte de otros desarrolladores.

### Patrones Arquitectónicos Recomendados

#### Arquitectura Hexagonal (Clean Architecture)
```java
// Domain Layer - Entidades de negocio
public class User {
    private Long id;
    private String email;
    private String name;
    
    // Lógica de negocio pura
    public boolean isEmailValid() {
        return email != null && email.contains("@");
    }
}

// Application Layer - Casos de uso
@Component
public class CreateUserUseCase {
    private final UserRepository userRepository;
    private final EmailValidator emailValidator;
    
    public User execute(CreateUserCommand command) {
        // Validar datos
        if (!emailValidator.isValid(command.getEmail())) {
            throw new InvalidEmailException();
        }
        
        // Crear usuario
        User user = new User(command.getEmail(), command.getName());
        return userRepository.save(user);
    }
}

// Infrastructure Layer - Controladores
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final CreateUserUseCase createUserUseCase;
    
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody CreateUserRequestDTO request) {
        CreateUserCommand command = new CreateUserCommand(request.getEmail(), request.getName());
        User user = createUserUseCase.execute(command);
        return ResponseEntity.ok(UserResponseDTO.from(user));
    }
}
```

**Justificación**: La arquitectura hexagonal separa claramente las responsabilidades, hace el código más testeable y permite cambiar implementaciones sin afectar la lógica de negocio.

### Estructura de Proyecto Óptima

```
src/main/java/com/company/project/
├── domain/
│   ├── models/           # Entidades de dominio
│   ├── repositories/     # Interfaces de repositorios
│   └── services/         # Servicios de dominio
├── application/
│   ├── usecases/         # Casos de uso
│   ├── commands/         # Comandos y queries
│   └── mappers/          # Mappers de aplicación
├── infrastructure/
│   ├── persistence/      # Implementaciones JPA
│   ├── web/             # Controladores REST
│   │   ├── controllers/
│   │   ├── dto/
│   │   └── mappers/
│   └── config/          # Configuraciones
└── shared/              # Utilidades compartidas
```

---

## Configuración y Setup

### Configuración de Aplicación

#### application.yml Estructurado
```yaml
# Configuración por perfiles
spring:
  profiles:
    active: ${ACTIVE_PROFILE:dev}
  
  # Configuración de base de datos
  datasource:
    driver-class-name: ${DB_DRIVER:org.postgresql.Driver}
    url: ${DB_URL:jdbc:postgresql://localhost:5432/myapp}
    username: ${DB_USERNAME:myapp}
    password: ${DB_PASSWORD:password}
    
  # JPA/Hibernate
  jpa:
    hibernate:
      ddl-auto: ${DDL_AUTO:validate}
    show-sql: false
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
        format_sql: true
        
  # Jackson
  jackson:
    default-property-inclusion: non_null
    serialization:
      write-dates-as-timestamps: false
    time-zone: UTC

# Configuración de la aplicación
app:
  security:
    jwt:
      secret: ${JWT_SECRET:default-secret-key}
      expiration: ${JWT_EXPIRATION:86400000}
  pagination:
    max-page-size: ${MAX_PAGE_SIZE:100}
    default-page-size: ${DEFAULT_PAGE_SIZE:20}
```

#### Clase de Configuración Tipada
```java
@ConfigurationProperties(prefix = "app")
@Data
@Validated
public class AppProperties {
    
    @Valid
    private Security security = new Security();
    
    @Valid
    private Pagination pagination = new Pagination();
    
    @Data
    public static class Security {
        @NotBlank
        private String jwtSecret;
        
        @Min(3600000) // Mínimo 1 hora
        private long jwtExpiration;
    }
    
    @Data
    public static class Pagination {
        @Max(1000)
        private int maxPageSize = 100;
        
        @Min(1)
        private int defaultPageSize = 20;
    }
}

// Habilitación en configuración principal
@Configuration
@EnableConfigurationProperties(AppProperties.class)
public class ApplicationConfig {
    // Configuraciones adicionales
}
```

### Perfiles de Entorno

#### Configuración por Perfil
```yaml
# application-dev.yml
spring:
  datasource:
    url: jdbc:h2:mem:testdb
    driver-class-name: org.h2.Driver
  h2:
    console:
      enabled: true
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true

logging:
  level:
    co.com.mycompany: DEBUG
    org.springframework.web: DEBUG

---
# application-prod.yml
spring:
  datasource:
    hikari:
      maximum-pool-size: 20
      minimum-idle: 5
      connection-timeout: 30000
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: false

logging:
  level:
    root: WARN
    co.com.mycompany: INFO
  pattern:
    console: "%d{ISO8601} [%thread] %-5level %logger{36} - %msg%n"
```

**Justificación**: La configuración tipada y por perfiles permite mantener configuraciones específicas para cada entorno de manera organizada y type-safe.

---

## Desarrollo de Controladores

### Anotaciones y Mejores Usos

#### Controlador Base con Mejores Prácticas
```java
@RestController
@RequestMapping("/api/v1/users")
@Validated
@Slf4j
public class UserController {
    
    private final UserService userService;
    private final UserMapper userMapper;
    
    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }
    
    @GetMapping
    public ResponseEntity<PagedResponse<UserResponseDTO>> getUsers(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") @Pattern(regexp = "asc|desc") String sortDir) {
        
        log.info("Fetching users - page: {}, size: {}, search: {}", page, size, search);
        
        Pageable pageable = PageRequest.of(page, size, 
            Sort.by(Sort.Direction.fromString(sortDir), sortBy));
        
        Page<User> users = userService.findUsers(search, pageable);
        PagedResponse<UserResponseDTO> response = PagedResponse.of(
            users.map(userMapper::toResponseDTO)
        );
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUser(
            @PathVariable @Min(1) Long id) {
        
        log.info("Fetching user with id: {}", id);
        
        return userService.findById(id)
            .map(userMapper::toResponseDTO)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(
            @Valid @RequestBody CreateUserRequestDTO request,
            UriComponentsBuilder uriBuilder) {
        
        log.info("Creating user with email: {}", request.getEmail());
        
        User user = userService.createUser(userMapper.toEntity(request));
        UserResponseDTO response = userMapper.toResponseDTO(user);
        
        URI location = uriBuilder
            .path("/api/v1/users/{id}")
            .buildAndExpand(user.getId())
            .toUri();
            
        return ResponseEntity.created(location).body(response);
    }
}
```

### Manejo de Parámetros y Headers

#### Validación Avanzada de Parámetros
```java
@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    
    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getOrders(
            @RequestParam(required = false) 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) 
            LocalDate startDate,
            
            @RequestParam(required = false) 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) 
            LocalDate endDate,
            
            @RequestParam(required = false) 
            @Valid @ValidEnum(enumClass = OrderStatus.class) 
            String status,
            
            @RequestHeader(value = "Accept-Language", defaultValue = "en") 
            String language,
            
            @RequestHeader(value = "X-Request-ID", required = false) 
            String requestId) {
        
        // Validación personalizada
        if (startDate != null && endDate != null && startDate.isAfter(endDate)) {
            throw new InvalidDateRangeException("Start date must be before end date");
        }
        
        // Procesamiento...
    }
}

// Validador personalizado para enums
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = EnumValidator.class)
public @interface ValidEnum {
    String message() default "Invalid enum value";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    Class<? extends Enum<?>> enumClass();
}
```

### Versionado de APIs

#### Estrategias de Versionado
```java
// 1. Versionado por URL
@RestController
@RequestMapping("/api/v1/users")
public class UserV1Controller { }

@RestController
@RequestMapping("/api/v2/users")
public class UserV2Controller { }

// 2. Versionado por Header
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @GetMapping(headers = "API-Version=1")
    public ResponseEntity<UserV1DTO> getUserV1(@PathVariable Long id) { }
    
    @GetMapping(headers = "API-Version=2")
    public ResponseEntity<UserV2DTO> getUserV2(@PathVariable Long id) { }
}

// 3. Versionado por Media Type
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @GetMapping(produces = "application/vnd.api+json;version=1")
    public ResponseEntity<UserV1DTO> getUserV1(@PathVariable Long id) { }
    
    @GetMapping(produces = "application/vnd.api+json;version=2")
    public ResponseEntity<UserV2DTO> getUserV2(@PathVariable Long id) { }
}
```

**Justificación**: El versionado por URL es más explícito y fácil de documentar, mientras que el versionado por headers mantiene URLs limpias pero es menos visible.

---

## Manejo de Datos

### DTOs y Mapeo de Entidades

#### Estructura de DTOs Robusta
```java
// Request DTO con validaciones
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserRequestDTO {
    
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    private String email;
    
    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).*$", 
             message = "Password must contain at least one lowercase, one uppercase and one digit")
    private String password;
    
    @Valid
    @NotNull(message = "Address is required")
    private AddressDTO address;
    
    @JsonProperty("phone_number")
    private String phoneNumber;
}

// Response DTO con información específica
@Data
@Builder
public class UserResponseDTO {
    private Long id;
    private String name;
    private String email;
    
    @JsonProperty("created_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private Instant createdAt;
    
    @JsonProperty("is_active")
    private Boolean isActive;
    
    private AddressResponseDTO address;
    
    // Método factory
    public static UserResponseDTO from(User user) {
        return UserResponseDTO.builder()
            .id(user.getId())
            .name(user.getName())
            .email(user.getEmail())
            .createdAt(user.getCreatedAt())
            .isActive(user.getIsActive())
            .address(AddressResponseDTO.from(user.getAddress()))
            .build();
    }
}
```

#### Mappers con MapStruct
```java
@Mapper(componentModel = "spring", uses = {AddressMapper.class})
public interface UserMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "password", source = "password", qualifiedByName = "encodePassword")
    User toEntity(CreateUserRequestDTO dto);
    
    @Mapping(target = "phoneNumber", source = "phoneNumber")
    UserResponseDTO toResponseDTO(User user);
    
    List<UserResponseDTO> toResponseDTOList(List<User> users);
    
    @Named("encodePassword")
    default String encodePassword(String password) {
        return new BCryptPasswordEncoder().encode(password);
    }
}
```

### Validaciones

#### Validaciones Personalizadas
```java
// Validador de unicidad
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = UniqueEmailValidator.class)
public @interface UniqueEmail {
    String message() default "Email already exists";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

@Component
public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {
    
    @Autowired
    private UserRepository userRepository;
    
    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        if (email == null) return true; // Dejar que @NotNull maneje esto
        return !userRepository.existsByEmail(email);
    }
}

// Validación de grupos
public interface OnCreate {}
public interface OnUpdate {}

@Data
public class UserDTO {
    
    @Null(groups = OnCreate.class, message = "ID must be null when creating")
    @NotNull(groups = OnUpdate.class, message = "ID is required when updating")
    private Long id;
    
    @UniqueEmail(groups = OnCreate.class)
    @Email
    private String email;
}

// Uso en controlador
@PostMapping
public ResponseEntity<UserResponseDTO> createUser(
        @Validated(OnCreate.class) @RequestBody UserDTO userDTO) {
    // Lógica de creación
}
```

### Serialización/Deserialización

#### Configuración Avanzada de Jackson
```java
@Configuration
public class JacksonConfig {
    
    @Bean
    @Primary
    public ObjectMapper objectMapper() {
        return JsonMapper.builder()
            .addModule(new JavaTimeModule())
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
            .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
            .configure(SerializationFeature.WRITE_EMPTY_JSON_ARRAYS, false)
            .configure(MapperFeature.DEFAULT_VIEW_INCLUSION, false)
            .propertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
            .build();
    }
}

// Uso de vistas JSON
public class Views {
    public static class Public {}
    public static class Internal extends Public {}
    public static class Admin extends Internal {}
}

@Data
public class UserResponseDTO {
    @JsonView(Views.Public.class)
    private Long id;
    
    @JsonView(Views.Public.class)
    private String name;
    
    @JsonView(Views.Internal.class)
    private String email;
    
    @JsonView(Views.Admin.class)
    private String internalNotes;
}

// Uso en controlador
@GetMapping("/{id}")
@JsonView(Views.Public.class)
public ResponseEntity<UserResponseDTO> getUser(@PathVariable Long id) {
    // Retorna solo campos marcados como Public
}
```

**Justificación**: Las vistas JSON permiten controlar qué información se expone según el contexto, mejorando la seguridad y flexibilidad de la API.

---

## Gestión de Errores

### Exception Handling Global

#### Manejo Centralizado de Excepciones
```java
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleValidationException(MethodArgumentNotValidException ex) {
        log.warn("Validation error: {}", ex.getMessage());
        
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> 
            errors.put(error.getField(), error.getDefaultMessage())
        );
        
        return ErrorResponse.builder()
            .status(HttpStatus.BAD_REQUEST.value())
            .error("Validation Failed")
            .message("Invalid input parameters")
            .details(errors)
            .timestamp(Instant.now())
            .path(getCurrentRequest().getRequestURI())
            .build();
    }
    
    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleEntityNotFound(EntityNotFoundException ex) {
        log.warn("Entity not found: {}", ex.getMessage());
        
        return ErrorResponse.builder()
            .status(HttpStatus.NOT_FOUND.value())
            .error("Resource Not Found")
            .message(ex.getMessage())
            .timestamp(Instant.now())
            .path(getCurrentRequest().getRequestURI())
            .build();
    }
    
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public ErrorResponse handleBusinessException(BusinessException ex) {
        log.warn("Business logic error: {}", ex.getMessage());
        
        return ErrorResponse.builder()
            .status(HttpStatus.UNPROCESSABLE_ENTITY.value())
            .error("Business Rule Violation")
            .message(ex.getMessage())
            .errorCode(ex.getErrorCode())
            .timestamp(Instant.now())
            .path(getCurrentRequest().getRequestURI())
            .build();
    }
    
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorResponse handleGenericException(Exception ex) {
        log.error("Unexpected error occurred", ex);
        
        return ErrorResponse.builder()
            .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
            .error("Internal Server Error")
            .message("An unexpected error occurred")
            .timestamp(Instant.now())
            .path(getCurrentRequest().getRequestURI())
            .build();
    }
    
    private HttpServletRequest getCurrentRequest() {
        return ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
            .getRequest();
    }
}
```

### Códigos de Estado HTTP Apropiados

#### Uso Semánticamente Correcto de Status Codes
```java
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    
    // 200 OK - Operación exitosa con contenido
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUser(@PathVariable Long id) {
        return userService.findById(id)
            .map(user -> ResponseEntity.ok(userMapper.toResponseDTO(user)))
            .orElse(ResponseEntity.notFound().build()); // 404 Not Found
    }
    
    // 201 Created - Recurso creado exitosamente
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody CreateUserRequestDTO request) {
        User user = userService.createUser(userMapper.toEntity(request));
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(user.getId())
            .toUri();
        return ResponseEntity.created(location).body(userMapper.toResponseDTO(user));
    }
    
    // 204 No Content - Operación exitosa sin contenido de respuesta
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
    
    // 409 Conflict - Conflicto con el estado actual del recurso
    @PostMapping("/{id}/activate")
    public ResponseEntity<UserResponseDTO> activateUser(@PathVariable Long id) {
        try {
            User user = userService.activateUser(id);
            return ResponseEntity.ok(userMapper.toResponseDTO(user));
        } catch (UserAlreadyActiveException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
    
    // 422 Unprocessable Entity - Error de lógica de negocio
    @PostMapping("/{id}/change-email")
    public ResponseEntity<UserResponseDTO> changeEmail(
            @PathVariable Long id, 
            @Valid @RequestBody ChangeEmailRequestDTO request) {
        try {
            User user = userService.changeEmail(id, request.getNewEmail());
            return ResponseEntity.ok(userMapper.toResponseDTO(user));
        } catch (EmailAlreadyInUseException ex) {
            throw new BusinessException("EMAIL_IN_USE", "The email is already in use by another user");
        }
    }
}
```

### Respuestas de Error Estandarizadas

#### Estructura de Error Consistente
```java
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {
    
    @JsonProperty("status")
    private int status;
    
    @JsonProperty("error")
    private String error;
    
    @JsonProperty("message")
    private String message;
    
    @JsonProperty("error_code")
    private String errorCode;
    
    @JsonProperty("details")
    private Object details;
    
    @JsonProperty("timestamp")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private Instant timestamp;
    
    @JsonProperty("path")
    private String path;
    
    @JsonProperty("trace_id")
    private String traceId;
}

// Ejemplo de respuesta de error de validación
{
  "status": 400,
  "error": "Validation Failed",
  "message": "Invalid input parameters",
  "details": {
    "email": "Email must be valid",
    "password": "Password must be at least 8 characters"
  },
  "timestamp": "2024-01-15T10:30:45.123Z",
  "path": "/api/v1/users",
  "trace_id": "abc123def456"
}
```

**Justificación**: Una estructura de error consistente facilita el manejo de errores por parte de los clientes y proporciona información útil para debugging sin exponer detalles internos sensibles.

---

## Seguridad

### Autenticación y Autorización

#### Configuración JWT Completa
```java
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
    
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }
    
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .exceptionHandling(exceptions -> 
                exceptions.authenticationEntryPoint(jwtAuthenticationEntryPoint))
            .authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/api/v1/auth/**").permitAll()
                .requestMatchers("/actuator/health").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/v1/public/**").permitAll()
                .requestMatchers("/api/v1/admin/**").hasRole("ADMIN")
                .requestMatchers("/api/v1/users/**").hasAnyRole("USER", "ADMIN")
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
            
        return http.build();
    }
}

// Servicio de autenticación
@Service
@Transactional
public class AuthenticationService {
    
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;
    
    public AuthenticationResponse authenticate(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        String token = tokenProvider.generateToken(userPrincipal);
        
        return AuthenticationResponse.builder()
            .token(token)
            .tokenType("Bearer")
            .expiresIn(tokenProvider.getExpirationTime())
            .user(UserResponseDTO.from(userPrincipal.getUser()))
            .build();
    }
    
    @PreAuthorize("hasRole('ADMIN') or #userId == authentication.principal.id")
    public UserResponseDTO getUserById(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return UserResponseDTO.from(user);
    }
}
```

#### Proveedor JWT Robusto
```java
@Component
@Slf4j
public class JwtTokenProvider {
    
    private final String jwtSecret;
    private final long jwtExpirationTime;
    
    public JwtTokenProvider(@Value("${app.security.jwt.secret}") String jwtSecret,
                           @Value("${app.security.jwt.expiration}") long jwtExpirationTime) {
        this.jwtSecret = jwtSecret;
        this.jwtExpirationTime = jwtExpirationTime;
    }
    
    public String generateToken(UserPrincipal userPrincipal) {
        Date expiryDate = new Date(System.currentTimeMillis() + jwtExpirationTime);
        
        return Jwts.builder()
            .setSubject(userPrincipal.getUsername())
            .setIssuedAt(new Date())
            .setExpiration(expiryDate)
            .claim("userId", userPrincipal.getId())
            .claim("roles", userPrincipal.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList()))
            .signWith(SignatureAlgorithm.HS512, jwtSecret)
            .compact();
    }
    
    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token);
            return true;
        } catch (SignatureException ex) {
            log.error("Invalid JWT signature");
        } catch (MalformedJwtException ex) {
            log.error("Invalid JWT token");
        } catch (ExpiredJwtException ex) {
            log.error("Expired JWT token");
        } catch (UnsupportedJwtException ex) {
            log.error("Unsupported JWT token");
        } catch (IllegalArgumentException ex) {
            log.error("JWT claims string is empty");
        }
        return false;
    }
    
    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parser()
            .setSigningKey(jwtSecret)
            .parseClaimsJws(token)
            .getBody();
        return claims.getSubject();
    }
}
```

### CORS y CSRF

#### Configuración CORS Segura
```java
@Configuration
public class CorsConfig {
    
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        
        // Especificar orígenes permitidos explícitamente
        configuration.setAllowedOriginPatterns(Arrays.asList(
            "http://localhost:3000",
            "http://localhost:4200",
            "https://*.mycompany.com"
        ));
        
        configuration.setAllowedMethods(Arrays.asList(
            "GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"
        ));
        
        configuration.setAllowedHeaders(Arrays.asList(
            "Authorization", "Content-Type", "X-Requested-With", 
            "Accept", "Origin", "Access-Control-Request-Method",
            "Access-Control-Request-Headers"
        ));
        
        configuration.setExposedHeaders(Arrays.asList(
            "Access-Control-Allow-Origin", "Access-Control-Allow-Credentials"
        ));
        
        configuration.setAllowCredentials(true);
        configuration.setMaxAge(3600L);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", configuration);
        
        return source;
    }
}
```

### Buenas Prácticas de Seguridad

#### Sanitización y Validación de Entrada
```java
// Validador personalizado contra XSS
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = NoHtmlValidator.class)
public @interface NoHtml {
    String message() default "HTML content is not allowed";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

@Component
public class NoHtmlValidator implements ConstraintValidator<NoHtml, String> {
    
    private static final Pattern HTML_PATTERN = 
        Pattern.compile("<[^>]+>", Pattern.CASE_INSENSITIVE);
    
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) return true;
        return !HTML_PATTERN.matcher(value).find();
    }
}

// Rate limiting
@Component
public class RateLimitingFilter implements Filter {
    
    private final RedisTemplate<String, String> redisTemplate;
    private final int maxRequests = 100;
    private final Duration window = Duration.ofMinutes(1);
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, 
                        FilterChain chain) throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String clientIp = getClientIpAddress(httpRequest);
        String key = "rate_limit:" + clientIp;
        
        String currentCount = redisTemplate.opsForValue().get(key);
        
        if (currentCount == null) {
            redisTemplate.opsForValue().set(key, "1", window);
        } else if (Integer.parseInt(currentCount) >= maxRequests) {
            HttpServletResponse httpResponse = (HttpServletResponse) response;
            httpResponse.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            httpResponse.getWriter().write("Rate limit exceeded");
            return;
        } else {
            redisTemplate.opsForValue().increment(key);
        }
        
        chain.doFilter(request, response);
    }
    
    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
```

**Justificación**: La implementación de múltiples capas de seguridad (autenticación, autorización, validación, rate limiting) proporciona defensa en profundidad contra various attack vectors.

---

## Testing

### Pruebas Unitarias e Integración

#### Estructura de Testing Completa
```java
// Pruebas unitarias del servicio
@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    
    @Mock
    private UserRepository userRepository;
    
    @Mock
    private PasswordEncoder passwordEncoder;
    
    @InjectMocks
    private UserService userService;
    
    @Test
    @DisplayName("Should create user successfully when valid data is provided")
    void shouldCreateUserSuccessfully() {
        // Given
        CreateUserRequest request = CreateUserRequest.builder()
            .name("John Doe")
            .email("john@example.com")
            .password("password123")
            .build();
        
        User savedUser = User.builder()
            .id(1L)
            .name("John Doe")
            .email("john@example.com")
            .build();
        
        when(userRepository.existsByEmail(request.getEmail())).thenReturn(false);
        when(passwordEncoder.encode(request.getPassword())).thenReturn("encoded_password");
        when(userRepository.save(any(User.class))).thenReturn(savedUser);
        
        // When
        User result = userService.createUser(request);
        
        // Then
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("John Doe");
        assertThat(result.getEmail()).isEqualTo("john@example.com");
        
        verify(userRepository).existsByEmail(request.getEmail());
        verify(passwordEncoder).encode(request.getPassword());
        verify(userRepository).save(any(User.class));
    }
    
    @Test
    @DisplayName("Should throw exception when email already exists")
    void shouldThrowExceptionWhenEmailExists() {
        // Given
        CreateUserRequest request = CreateUserRequest.builder()
            .email("existing@example.com")
            .build();
        
        when(userRepository.existsByEmail(request.getEmail())).thenReturn(true);
        
        // When & Then
        assertThatThrownBy(() -> userService.createUser(request))
            .isInstanceOf(BusinessException.class)
            .hasMessage("Email already exists");
            
        verify(userRepository).existsByEmail(request.getEmail());
        verifyNoMoreInteractions(userRepository, passwordEncoder);
    }
}
```

### Test Slices de Spring Boot

#### Pruebas de Controlador Web
```java
@WebMvcTest(UserController.class)
@Import({SecurityConfig.class, JwtTokenProvider.class})
class UserControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private UserService userService;
    
    @MockBean
    private UserMapper userMapper;
    
    @MockBean
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    
    @Test
    @DisplayName("Should return user when valid ID is provided")
    @WithMockUser(roles = "USER")
    void shouldReturnUserWhenValidId() throws Exception {
        // Given
        Long userId = 1L;
        User user = User.builder()
            .id(userId)
            .name("John Doe")
            .email("john@example.com")
            .build();
        
        UserResponseDTO responseDTO = UserResponseDTO.builder()
            .id(userId)
            .name("John Doe")
            .email("john@example.com")
            .build();
        
        when(userService.findById(userId)).thenReturn(Optional.of(user));
        when(userMapper.toResponseDTO(user)).thenReturn(responseDTO);
        
        // When & Then
        mockMvc.perform(get("/api/v1/users/{id}", userId)
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(userId))
            .andExpect(jsonPath("$.name").value("John Doe"))
            .andExpect(jsonPath("$.email").value("john@example.com"));
    }
    
    @Test
    @DisplayName("Should return 404 when user not found")
    @WithMockUser(roles = "USER")
    void shouldReturn404WhenUserNotFound() throws Exception {
        // Given
        Long userId = 999L;
        when(userService.findById(userId)).thenReturn(Optional.empty());
        
        // When & Then
        mockMvc.perform(get("/api/v1/users/{id}", userId))
            .andExpect(status().isNotFound());
    }
    
    @Test
    @DisplayName("Should create user successfully with valid data")
    @WithMockUser(roles = "ADMIN")
    void shouldCreateUserSuccessfully() throws Exception {
        // Given
        CreateUserRequestDTO request = CreateUserRequestDTO.builder()
            .name("John Doe")
            .email("john@example.com")
            .password("password123")
            .build();
        
        User createdUser = User.builder()
            .id(1L)
            .name("John Doe")
            .email("john@example.com")
            .build();
        
        UserResponseDTO responseDTO = UserResponseDTO.builder()
            .id(1L)
            .name("John Doe")
            .email("john@example.com")
            .build();
        
        when(userMapper.toEntity(request)).thenReturn(new User());
        when(userService.createUser(any(User.class))).thenReturn(createdUser);
        when(userMapper.toResponseDTO(createdUser)).thenReturn(responseDTO);
        
        // When & Then
        mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "name": "John Doe",
                        "email": "john@example.com",
                        "password": "password123"
                    }
                    """))
            .andExpect(status().isCreated())
            .andExpect(header().exists("Location"))
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("John Doe"));
    }
}
```

#### Pruebas de Repositorio JPA
```java
@DataJpaTest
@TestPropertySource(properties = {
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.datasource.url=jdbc:h2:mem:testdb"
})
class UserRepositoryTest {
    
    @Autowired
    private TestEntityManager entityManager;
    
    @Autowired
    private UserRepository userRepository;
    
    @Test
    @DisplayName("Should find user by email")
    void shouldFindUserByEmail() {
        // Given
        User user = User.builder()
            .name("John Doe")
            .email("john@example.com")
            .password("encoded_password")
            .build();
        entityManager.persistAndFlush(user);
        
        // When
        Optional<User> found = userRepository.findByEmail("john@example.com");
        
        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("John Doe");
    }
    
    @Test
    @DisplayName("Should return empty when email not found")
    void shouldReturnEmptyWhenEmailNotFound() {
        // When
        Optional<User> found = userRepository.findByEmail("nonexistent@example.com");
        
        // Then
        assertThat(found).isEmpty();
    }
    
    @Test
    @DisplayName("Should check if email exists")
    void shouldCheckIfEmailExists() {
        // Given
        User user = User.builder()
            .name("John Doe")
            .email("existing@example.com")
            .password("password")
            .build();
        entityManager.persistAndFlush(user);
        
        // When & Then
        assertThat(userRepository.existsByEmail("existing@example.com")).isTrue();
        assertThat(userRepository.existsByEmail("nonexistent@example.com")).isFalse();
    }
}
```

### Mocking y Fixtures

#### Test Data Builders y Fixtures
```java
// Test Data Builder Pattern
public class UserTestDataBuilder {
    
    private Long id = 1L;
    private String name = "John Doe";
    private String email = "john@example.com";
    private String password = "password123";
    private Boolean isActive = true;
    private Instant createdAt = Instant.now();
    
    public static UserTestDataBuilder aUser() {
        return new UserTestDataBuilder();
    }
    
    public UserTestDataBuilder withId(Long id) {
        this.id = id;
        return this;
    }
    
    public UserTestDataBuilder withName(String name) {
        this.name = name;
        return this;
    }
    
    public UserTestDataBuilder withEmail(String email) {
        this.email = email;
        return this;
    }
    
    public UserTestDataBuilder inactive() {
        this.isActive = false;
        return this;
    }
    
    public User build() {
        return User.builder()
            .id(id)
            .name(name)
            .email(email)
            .password(password)
            .isActive(isActive)
            .createdAt(createdAt)
            .build();
    }
    
    public CreateUserRequestDTO buildRequestDTO() {
        return CreateUserRequestDTO.builder()
            .name(name)
            .email(email)
            .password(password)
            .build();
    }
}

// Uso en tests
@Test
void shouldCreateInactiveUser() {
    // Given
    User inactiveUser = aUser()
        .withEmail("inactive@example.com")
        .inactive()
        .build();
        
    // When & Then...
}
```

#### Pruebas de Integración Completas
```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class UserIntegrationTest {
    
    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15")
        .withDatabaseName("testdb")
        .withUsername("test")
        .withPassword("test");
    
    @Autowired
    private TestRestTemplate restTemplate;
    
    @Autowired
    private UserRepository userRepository;
    
    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }
    
    @Test
    @Transactional
    @Rollback
    void shouldCreateUserEndToEnd() {
        // Given
        CreateUserRequestDTO request = CreateUserRequestDTO.builder()
            .name("Integration Test User")
            .email("integration@example.com")
            .password("password123")
            .build();
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<CreateUserRequestDTO> entity = new HttpEntity<>(request, headers);
        
        // When
        ResponseEntity<UserResponseDTO> response = restTemplate.exchange(
            "/api/v1/users",
            HttpMethod.POST,
            entity,
            UserResponseDTO.class
        );
        
        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getName()).isEqualTo("Integration Test User");
        
        // Verify in database
        Optional<User> savedUser = userRepository.findByEmail("integration@example.com");
        assertThat(savedUser).isPresent();
        assertThat(savedUser.get().getName()).isEqualTo("Integration Test User");
    }
}
```

**Justificación**: Una estrategia de testing completa que incluye unit tests, integration tests y test slices asegura la calidad del código en todos los niveles, desde la lógica de negocio hasta la integración completa.

---

## Performance y Escalabilidad

### Caching

#### Estrategia de Cache Multinivel
```java
@Configuration
@EnableCaching
public class CacheConfig {
    
    @Bean
    @Primary
    public CacheManager cacheManager() {
        RedisCacheManager.Builder builder = RedisCacheManager
            .RedisCacheManagerBuilder
            .fromConnectionFactory(redisConnectionFactory())
            .cacheDefaults(cacheConfiguration());
        
        return builder.build();
    }
    
    @Bean
    public RedisCacheConfiguration cacheConfiguration() {
        return RedisCacheConfiguration.defaultCacheConfig()
            .entryTtl(Duration.ofHours(1))
            .serializeKeysWith(RedisSerializationContext.SerializationPair
                .fromSerializer(new StringRedisSerializer()))
            .serializeValuesWith(RedisSerializationContext.SerializationPair
                .fromSerializer(new GenericJackson2JsonRedisSerializer()));
    }
    
    @Bean
    public LettuceConnectionFactory redisConnectionFactory() {
        return new LettuceConnectionFactory(
            new RedisStandaloneConfiguration("localhost", 6379));
    }
}

// Servicio con cache optimizado
@Service
@CacheConfig(cacheNames = "users")
public class UserService {
    
    @Cacheable(key = "#id", unless = "#result == null")
    public Optional<User> findById(Long id) {
        log.info("Fetching user from database: {}", id);
        return userRepository.findById(id);
    }
    
    @Cacheable(key = "#email", unless = "#result == null")
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    @CachePut(key = "#result.id")
    public User updateUser(User user) {
        return userRepository.save(user);
    }
    
    @CacheEvict(key = "#id")
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    
    @CacheEvict(allEntries = true)
    public void clearUserCache() {
        log.info("Clearing all user cache entries");
    }
}

// Cache personalizado para queries complejas
@Component
public class UserStatisticsService {
    
    private final RedisTemplate<String, Object> redisTemplate;
    private final UserRepository userRepository;
    
    public UserStatistics getUserStatistics() {
        String cacheKey = "user:statistics";
        
        UserStatistics cached = (UserStatistics) redisTemplate
            .opsForValue().get(cacheKey);
            
        if (cached != null) {
            return cached;
        }
        
        UserStatistics statistics = calculateStatistics();
        redisTemplate.opsForValue().set(cacheKey, statistics, Duration.ofMinutes(30));
        
        return statistics;
    }
    
    private UserStatistics calculateStatistics() {
        return UserStatistics.builder()
            .totalUsers(userRepository.count())
            .activeUsers(userRepository.countByIsActiveTrue())
            .newUsersToday(userRepository.countByCreatedAtAfter(
                LocalDateTime.now().minusDays(1).atZone(ZoneId.systemDefault()).toInstant()))
            .build();
    }
}
```

### Paginación

#### Paginación Eficiente y Consistente
```java
// Respuesta paginada estandarizada
@Data
@Builder
public class PagedResponse<T> {
    private List<T> content;
    private PageMetadata page;
    
    @Data
    @Builder
    public static class PageMetadata {
        private int number;
        private int size;
        private long totalElements;
        private int totalPages;
        private boolean first;
        private boolean last;
        private boolean hasNext;
        private boolean hasPrevious;
    }
    
    public static <T> PagedResponse<T> of(Page<T> page) {
        return PagedResponse.<T>builder()
            .content(page.getContent())
            .page(PageMetadata.builder()
                .number(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .build())
            .build();
    }
}

// Controlador con paginación avanzada
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    
    @GetMapping
    public ResponseEntity<PagedResponse<UserResponseDTO>> getUsers(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") @Pattern(regexp = "asc|desc") String sortDir,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate createdAfter,
            @RequestParam(required = false) Boolean isActive) {
        
        Sort sort = Sort.by(Sort.Direction.fromString(sortDir), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        
        UserSearchCriteria criteria = UserSearchCriteria.builder()
            .search(search)
            .createdAfter(createdAfter)
            .isActive(isActive)
            .build();
        
        Page<User> users = userService.findUsers(criteria, pageable);
        PagedResponse<UserResponseDTO> response = PagedResponse.of(
            users.map(userMapper::toResponseDTO)
        );
        
        return ResponseEntity.ok(response);
    }
}

// Repositorio con queries optimizadas
@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {
    
    @Query("SELECT u FROM User u WHERE " +
           "(:search IS NULL OR LOWER(u.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%'))) AND " +
           "(:isActive IS NULL OR u.isActive = :isActive) AND " +
           "(:createdAfter IS NULL OR u.createdAt >= :createdAfter)")
    Page<User> findUsersWithCriteria(
        @Param("search") String search,
        @Param("isActive") Boolean isActive,
        @Param("createdAfter") Instant createdAfter,
        Pageable pageable
    );
}
```

### Optimizaciones de Consultas

#### JPA Performance Tuning
```java
// Entidad optimizada con índices
@Entity
@Table(name = "users", indexes = {
    @Index(name = "idx_user_email", columnList = "email"),
    @Index(name = "idx_user_active_created", columnList = "is_active, created_at"),
    @Index(name = "idx_user_name", columnList = "name")
})
@NamedEntityGraph(
    name = "User.withProfile",
    attributeNodes = @NamedAttributeNode("profile")
)
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_seq")
    @SequenceGenerator(name = "user_seq", sequenceName = "user_sequence", allocationSize = 50)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 100)
    private String email;
    
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "profile_id")
    private UserProfile profile;
    
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    @BatchSize(size = 25)
    private Set<Order> orders = new HashSet<>();
}

// Repositorio con optimizaciones
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    @EntityGraph("User.withProfile")
    @Query("SELECT u FROM User u WHERE u.id = :id")
    Optional<User> findByIdWithProfile(@Param("id") Long id);
    
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.orders WHERE u.id = :id")
    Optional<User> findByIdWithOrders(@Param("id") Long id);
    
    // Proyección para casos donde no necesitamos toda la entidad
    @Query("SELECT new co.com.datacom.dto.UserSummaryDTO(u.id, u.name, u.email) " +
           "FROM User u WHERE u.isActive = true")
    List<UserSummaryDTO> findActiveUserSummaries();
    
    // Batch operations
    @Modifying
    @Query("UPDATE User u SET u.isActive = false WHERE u.lastLoginAt < :cutoffDate")
    int deactivateInactiveUsers(@Param("cutoffDate") Instant cutoffDate);
}

// Service con optimizaciones
@Service
@Transactional(readOnly = true)
public class UserService {
    
    // Bulk operations para mejor performance
    @Transactional
    public void bulkUpdateUserStatus(List<Long> userIds, boolean isActive) {
        userRepository.bulkUpdateStatus(userIds, isActive);
    }
    
    // Lazy loading controlado
    public UserDetailsDTO getUserWithDetails(Long id) {
        return userRepository.findByIdWithProfile(id)
            .map(user -> {
                UserDetailsDTO dto = userMapper.toDetailsDTO(user);
                // Cargar orders solo si es necesario
                if (dto.getOrderCount() > 0) {
                    dto.setRecentOrders(orderService.getRecentOrdersByUser(id, 5));
                }
                return dto;
            })
            .orElseThrow(() -> new EntityNotFoundException("User not found"));
    }
}
```

**Justificación**: Las optimizaciones de performance son críticas en aplicaciones empresariales para manejar cargas altas de usuarios y grandes volúmenes de datos de manera eficiente.

---

## Documentación

### OpenAPI/Swagger

#### Configuración Completa de OpenAPI
```java
@Configuration
public class OpenApiConfig {
    
    @Bean
    public OpenAPI customOpenAPI(@Value("${app.version:1.0.0}") String appVersion) {
        return new OpenAPI()
            .info(new Info()
                .title("User Management API")
                .version(appVersion)
                .description("Comprehensive API for user management operations")
                .termsOfService("https://mycompany.com/terms")
                .contact(new Contact()
                    .name("API Support Team")
                    .email("api-support@mycompany.com")
                    .url("https://mycompany.com/support"))
                .license(new License()
                    .name("Apache 2.0")
                    .url("https://www.apache.org/licenses/LICENSE-2.0")))
            .servers(Arrays.asList(
                new Server().url("https://api.mycompany.com").description("Production server"),
                new Server().url("https://staging-api.mycompany.com").description("Staging server"),
                new Server().url("http://localhost:8080").description("Development server")))
            .components(new Components()
                .addSecuritySchemes("bearer-jwt", new SecurityScheme()
                    .type(SecurityScheme.Type.HTTP)
                    .scheme("bearer")
                    .bearerFormat("JWT")
                    .description("JWT token for authentication")));
    }
    
    @Bean
    public GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
            .group("public")
            .pathsToMatch("/api/v1/public/**")
            .build();
    }
    
    @Bean
    public GroupedOpenApi adminApi() {
        return GroupedOpenApi.builder()
            .group("admin")
            .pathsToMatch("/api/v1/admin/**")
            .build();
    }
}
```

#### Documentación Detallada de Endpoints
```java
@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "User Management", description = "Operations related to user management")
@SecurityRequirement(name = "bearer-jwt")
public class UserController {
    
    @Operation(
        summary = "Get user by ID",
        description = "Retrieves a single user by their unique identifier",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "User found successfully",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = UserResponseDTO.class)
                )
            ),
            @ApiResponse(
                responseCode = "404",
                description = "User not found",
                content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
                )
            ),
            @ApiResponse(
                responseCode = "401",
                description = "Unauthorized - Invalid or missing authentication token"
            ),
            @ApiResponse(
                responseCode = "403",
                description = "Forbidden - Insufficient permissions"
            )
        }
    )
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUser(
            @Parameter(
                description = "Unique identifier of the user",
                required = true,
                example = "1"
            )
            @PathVariable @Min(1) Long id) {
        
        return userService.findById(id)
            .map(userMapper::toResponseDTO)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @Operation(
        summary = "Create new user",
        description = "Creates a new user with the provided information",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "User creation data",
            required = true,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = CreateUserRequestDTO.class)
            )
        )
    )
    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(
            @Valid @RequestBody CreateUserRequestDTO request,
            UriComponentsBuilder uriBuilder) {
        
        User user = userService.createUser(userMapper.toEntity(request));
        UserResponseDTO response = userMapper.toResponseDTO(user);
        
        URI location = uriBuilder
            .path("/api/v1/users/{id}")
            .buildAndExpand(user.getId())
            .toUri();
            
        return ResponseEntity.created(location).body(response);
    }
    
    @Operation(
        summary = "Search users",
        description = "Search and filter users with pagination support",
        parameters = {
            @Parameter(name = "page", description = "Page number (0-based)", example = "0"),
            @Parameter(name = "size", description = "Page size (max 100)", example = "20"),
            @Parameter(name = "search", description = "Search term for name or email", example = "john"),
            @Parameter(name = "sortBy", description = "Field to sort by", example = "name"),
            @Parameter(name = "sortDir", description = "Sort direction", example = "asc")
        }
    )
    @GetMapping
    public ResponseEntity<PagedResponse<UserResponseDTO>> getUsers(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") @Pattern(regexp = "asc|desc") String sortDir) {
        
        // Implementation...
        return ResponseEntity.ok(response);
    }
}
```

### Documentación de DTOs con Esquemas
```java
@Data
@Builder
@Schema(description = "User creation request")
public class CreateUserRequestDTO {
    
    @Schema(
        description = "Full name of the user",
        example = "John Doe",
        minLength = 2,
        maxLength = 50
    )
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50)
    private String name;
    
    @Schema(
        description = "Email address of the user",
        example = "john.doe@example.com",
        format = "email",
        maxLength = 100
    )
    @NotBlank(message = "Email is required")
    @Email
    @Size(max = 100)
    private String email;
    
    @Schema(
        description = "User password",
        example = "SecurePassword123!",
        minLength = 8,
        format = "password"
    )
    @NotBlank(message = "Password is required")
    @Size(min = 8)
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).*$")
    private String password;
    
    @Schema(description = "User address information")
    @Valid
    @NotNull
    private AddressDTO address;
}

@Data
@Builder
@Schema(description = "User response data")
public class UserResponseDTO {
    
    @Schema(description = "Unique identifier", example = "1")
    private Long id;
    
    @Schema(description = "Full name", example = "John Doe")
    private String name;
    
    @Schema(description = "Email address", example = "john.doe@example.com")
    private String email;
    
    @Schema(description = "Account creation timestamp", example = "2024-01-15T10:30:45.123Z")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private Instant createdAt;
    
    @Schema(description = "Account status", example = "true")
    private Boolean isActive;
}
```

### Ejemplos de Uso

#### Documentación con Ejemplos Reales
```java
@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    
    @Operation(
        summary = "Create order",
        examples = {
            @ExampleObject(
                name = "Basic Order",
                summary = "Simple order with single item",
                value = """
                    {
                        "customer_id": 1,
                        "items": [
                            {
                                "product_id": 10,
                                "quantity": 2,
                                "unit_price": 29.99
                            }
                        ],
                        "shipping_address": {
                            "street": "123 Main St",
                            "city": "Springfield",
                            "state": "IL",
                            "zip_code": "62701",
                            "country": "US"
                        }
                    }
                    """
            ),
            @ExampleObject(
                name = "Bulk Order",
                summary = "Order with multiple items and discount",
                value = """
                    {
                        "customer_id": 1,
                        "items": [
                            {
                                "product_id": 10,
                                "quantity": 5,
                                "unit_price": 29.99
                            },
                            {
                                "product_id": 15,
                                "quantity": 2,
                                "unit_price": 49.99
                            }
                        ],
                        "discount_code": "BULK10",
                        "shipping_address": {
                            "street": "456 Business Ave",
                            "city": "Chicago",
                            "state": "IL",
                            "zip_code": "60601",
                            "country": "US"
                        }
                    }
                    """
            )
        }
    )
    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder(
            @Valid @RequestBody CreateOrderRequestDTO request) {
        // Implementation
    }
}
```

**Justificación**: Una documentación completa y bien estructurada facilita la adopción de la API por parte de otros desarrolladores y reduce significativamente el tiempo de integración.

---

## Monitoreo y Observabilidad

### Actuator Endpoints

#### Configuración Completa de Actuator
```java
# application.yml - Configuración de Actuator
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus,loggers,env,beans
      base-path: /actuator
  endpoint:
    health:
      show-details: when_authorized
      show-components: always
      probes:
        enabled: true
    info:
      enabled: true
    metrics:
      enabled: true
  health:
    disk-space:
      enabled: true
      threshold: 10GB
    redis:
      enabled: true
    db:
      enabled: true
  info:
    build:
      enabled: true
    git:
      enabled: true
      mode: full
    java:
      enabled: true
    env:
      enabled: true
  metrics:
    export:
      prometheus:
        enabled: true
    distribution:
      percentiles-histogram:
        http.server.requests: true
      percentiles:
        http.server.requests: 0.5, 0.9, 0.95, 0.99
```

#### Health Indicators Personalizados
```java
@Component
public class DatabaseHealthIndicator implements HealthIndicator {
    
    private final DataSource dataSource;
    
    @Override
    public Health health() {
        try (Connection connection = dataSource.getConnection()) {
            if (connection.isValid(1)) {
                return Health.up()
                    .withDetail("database", "PostgreSQL")
                    .withDetail("validationQuery", "SELECT 1")
                    .build();
            } else {
                return Health.down()
                    .withDetail("error", "Database connection validation failed")
                    .build();
            }
        } catch (Exception ex) {
            return Health.down()
                .withDetail("error", ex.getMessage())
                .build();
        }
    }
}

@Component
public class ExternalServiceHealthIndicator implements HealthIndicator {
    
    private final RestTemplate restTemplate;
    private final String externalServiceUrl;
    
    @Override
    public Health health() {
        try {
            ResponseEntity<String> response = restTemplate.getForEntity(
                externalServiceUrl + "/health", String.class);
                
            if (response.getStatusCode().is2xxSuccessful()) {
                return Health.up()
                    .withDetail("service", "External API")
                    .withDetail("url", externalServiceUrl)
                    .withDetail("status", response.getStatusCode())
                    .build();
            } else {
                return Health.down()
                    .withDetail("service", "External API")
                    .withDetail("error", "Unexpected status: " + response.getStatusCode())
                    .build();
            }
        } catch (Exception ex) {
            return Health.down()
                .withDetail("service", "External API")
                .withDetail("error", ex.getMessage())
                .build();
        }
    }
}

// Contributor de información personalizada
@Component
public class CustomInfoContributor implements InfoContributor {
    
    private final UserRepository userRepository;
    
    @Override
    public void contribute(Info.Builder builder) {
        Map<String, Object> details = new HashMap<>();
        details.put("total-users", userRepository.count());
        details.put("active-users", userRepository.countByIsActiveTrue());
        details.put("app-uptime", ManagementFactory.getRuntimeMXBean().getUptime());
        
        builder.withDetail("application", details);
    }
}
```

### Logging Estructurado

#### Configuración de Logging Avanzada
```xml
<!-- logback-spring.xml -->
<configuration>
    <springProfile name="!prod">
        <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
            <encoder class="net.logstash.logback.encoder.LoggingEventCompositeJsonEncoder">
                <providers>
                    <timestamp/>
                    <logLevel/>
                    <loggerName/>
                    <message/>
                    <mdc/>
                    <stackTrace/>
                </providers>
            </encoder>
        </appender>
        
        <root level="INFO">
            <appender-ref ref="CONSOLE"/>
        </root>
    </springProfile>
    
    <springProfile name="prod">
        <appender name="FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
            <file>/var/log/myapp/application.log</file>
            <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
                <fileNamePattern>/var/log/myapp/application.%d{yyyy-MM-dd}.%i.gz</fileNamePattern>
                <maxFileSize>100MB</maxFileSize>
                <maxHistory>30</maxHistory>
                <totalSizeCap>3GB</totalSizeCap>
            </rollingPolicy>
            <encoder class="net.logstash.logback.encoder.LoggingEventCompositeJsonEncoder">
                <providers>
                    <timestamp/>
                    <logLevel/>
                    <loggerName/>
                    <message/>
                    <mdc/>
                    <stackTrace/>
                </providers>
            </encoder>
        </appender>
        
        <root level="WARN">
            <appender-ref ref="FILE"/>
        </root>
        
        <logger name="co.com.mycompany" level="INFO"/>
    </springProfile>
</configuration>
```

#### Filtro de Logging de Requests
```java
@Component
@Slf4j
public class RequestLoggingFilter implements Filter {
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, 
                        FilterChain chain) throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        String requestId = UUID.randomUUID().toString();
        String userAgent = httpRequest.getHeader("User-Agent");
        String clientIp = getClientIpAddress(httpRequest);
        
        // Agregar contexto al MDC
        MDC.put("requestId", requestId);
        MDC.put("method", httpRequest.getMethod());
        MDC.put("uri", httpRequest.getRequestURI());
        MDC.put("clientIp", clientIp);
        MDC.put("userAgent", userAgent);
        
        long startTime = System.currentTimeMillis();
        
        try {
            chain.doFilter(request, response);
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            
            log.info("Request completed - method: {}, uri: {}, status: {}, duration: {}ms",
                httpRequest.getMethod(),
                httpRequest.getRequestURI(),
                httpResponse.getStatus(),
                duration);
                
            // Limpiar MDC
            MDC.clear();
        }
    }
    
    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
```

### Métricas y Health Checks

#### Métricas Personalizadas con Micrometer
```java
@Component
public class UserMetrics {
    
    private final Counter userCreationCounter;
    private final Timer userCreationTimer;
    private final Gauge activeUsersGauge;
    
    public UserMetrics(MeterRegistry meterRegistry, UserRepository userRepository) {
        this.userCreationCounter = Counter.builder("users.created.total")
            .description("Total number of users created")
            .register(meterRegistry);
            
        this.userCreationTimer = Timer.builder("users.creation.duration")
            .description("Time taken to create a user")
            .register(meterRegistry);
            
        this.activeUsersGauge = Gauge.builder("users.active.count")
            .description("Number of active users")
            .register(meterRegistry, userRepository, UserRepository::countByIsActiveTrue);
    }
    
    public void incrementUserCreation() {
        userCreationCounter.increment();
    }
    
    public Timer.Sample startUserCreationTimer() {
        return Timer.start();
    }
    
    public void recordUserCreation(Timer.Sample sample) {
        sample.stop(userCreationTimer);
    }
}

// Uso en servicio
@Service
public class UserService {
    
    private final UserMetrics userMetrics;
    
    @Transactional
    public User createUser(CreateUserRequest request) {
        Timer.Sample sample = userMetrics.startUserCreationTimer();
        
        try {
            // Lógica de creación...
            User user = userRepository.save(newUser);
            
            userMetrics.incrementUserCreation();
            return user;
        } finally {
            userMetrics.recordUserCreation(sample);
        }
    }
}

// Health check personalizado para dependencias críticas
@Component
public class CriticalDependenciesHealthIndicator implements HealthIndicator {
    
    private final List<HealthIndicator> criticalDependencies;
    
    @Override
    public Health health() {
        boolean allHealthy = criticalDependencies.stream()
            .allMatch(indicator -> indicator.health().getStatus() == Status.UP);
            
        if (allHealthy) {
            return Health.up()
                .withDetail("critical-dependencies", "All systems operational")
                .build();
        } else {
            return Health.down()
                .withDetail("critical-dependencies", "One or more critical systems are down")
                .build();
        }
    }
}
```

#### Configuración de Observabilidad con Distributed Tracing
```java
@Configuration
public class TracingConfig {
    
    @Bean
    public Sender sender() {
        return OkHttpSender.create("http://jaeger:14268/api/traces");
    }
    
    @Bean
    public AsyncReporter<Span> spanReporter() {
        return AsyncReporter.create(sender());
    }
    
    @Bean
    public Tracing tracing() {
        return Tracing.newBuilder()
            .localServiceName("user-service")
            .spanReporter(spanReporter())
            .sampler(Sampler.create(1.0f)) // 100% sampling for demo
            .build();
    }
    
    @Bean
    public HttpTracing httpTracing(Tracing tracing) {
        return HttpTracing.create(tracing);
    }
    
    @Bean
    public Filter tracingFilter(HttpTracing httpTracing) {
        return TracingFilter.create(httpTracing);
    }
}

// Anotaciones para tracing personalizado
@Component
public class UserService {
    
    private final Tracing tracing;
    
    @NewSpan("user-validation")
    public boolean validateUser(@SpanTag("user.id") Long userId) {
        Span span = tracing.tracer().nextSpan()
            .name("validate-user-business-rules")
            .tag("user.id", String.valueOf(userId));
            
        try (Tracer.SpanInScope ws = tracing.tracer().withSpanInScope(span.start())) {
            // Lógica de validación...
            return true;
        } finally {
            span.end();
        }
    }
}
```

**Justificación**: Un sistema completo de observabilidad permite detectar problemas proactivamente, optimizar el rendimiento y facilitar el debugging en entornos distribuidos de producción.

---

## Conclusión

Esta guía presenta un enfoque integral para el desarrollo de APIs REST con Spring Boot, cubriendo desde los fundamentos arquitectónicos hasta técnicas avanzadas de optimización y monitoreo. 

### Puntos Clave para el Éxito:

1. **Arquitectura Limpia**: Separar claramente las responsabilidades usando patrones como arquitectura hexagonal
2. **Seguridad por Diseño**: Implementar múltiples capas de seguridad desde el inicio
3. **Testing Comprehensivo**: Mantener una cobertura de pruebas robusta en todos los niveles
4. **Performance desde el Inicio**: Considerar optimizaciones de cache, paginación y consultas desde las primeras iteraciones
5. **Observabilidad Completa**: Implementar logging, métricas y trazabilidad para facilitar el mantenimiento

### Herramientas Recomendadas:

- **Desarrollo**: Spring Boot 3.x, MapStruct, Lombok
- **Testing**: JUnit 5, Mockito, Testcontainers
- **Seguridad**: Spring Security, JWT
- **Cache**: Redis, Spring Cache
- **Documentación**: OpenAPI 3, Swagger UI
- **Monitoreo**: Micrometer, Prometheus, Grafana
- **Base de Datos**: PostgreSQL, HikariCP

La implementación consistente de estas prácticas resultará en APIs REST robustas, escalables y mantenibles que cumplan con los estándares empresariales más exigentes. 