# Plan: Rediseño del Sistema de Niveles de Aprobación - Supply Orders

## Contexto del Problema

### Situación Actual
- Campo `nivelAprobacion` en `SupplyOrder` es un `String` genérico
- No hay validación de rangos de monto ni reglas de aprobación
- Falta automatización en la asignación de aprobadores

### Nuevos Requerimientos de Negocio
**Tres niveles de aprobación definidos:**

1. **CUANTIA_SIMPLE_LOGISTICA**
   - Rango: $0 - $5,694,000
   - Requiere: VoBo del **Líder** + Decisión del **Líder**

2. **CUANTIA_SIMPLE_GENERAL**
   - Rango: $0 - $5,694,000
   - Requiere: VoBo del **Líder** + Decisión del **Subdirector a Cargo**

3. **MINIMA_CUANTIA**
   - Rango: $5,694,000 - $21,352,500
   - Requiere: VoBo del **Subdirector a Cargo** + Decisión del **Subdirector Administrativo**

### Flujo de Usuario Requerido
1. Frontend obtiene niveles disponibles con rangos de monto
2. Usuario selecciona nivel en formulario de creación
3. Sistema devuelve aprobadores asignados para ese nivel
4. Usuario completa formulario con aprobadores pre-asignados

---

## Arquitectura de la Solución

### 1. Modelo de Dominio

#### ApprovalLevel Enum
```java
public enum ApprovalLevel {
    CUANTIA_SIMPLE_LOGISTICA(
        "Cuantía Simple Logística", 
        new BigDecimal("0"), 
        new BigDecimal("5694000"),
        "LIDER",
        "LIDER"
    ),
    CUANTIA_SIMPLE_GENERAL(
        "Cuantía Simple General", 
        new BigDecimal("0"), 
        new BigDecimal("5694000"),
        "LIDER",
        "SUBDIRECTOR_A_CARGO"
    ),
    MINIMA_CUANTIA(
        "Mínima Cuantía", 
        new BigDecimal("5694000"), 
        new BigDecimal("21352500"),
        "SUBDIRECTOR_A_CARGO",
        "SUBDIRECTOR_ADMINISTRATIVO"
    );
    
    private final String description;
    private final BigDecimal minAmount;
    private final BigDecimal maxAmount;
    private final String voBoRole;      // ⭐ FUNDAMENTAL para saber qué rol da VoBo
    private final String decisionRole;  // ⭐ FUNDAMENTAL para saber qué rol decide
    
    // Constructor y getters
    ApprovalLevel(String description, BigDecimal minAmount, BigDecimal maxAmount, 
                  String voBoRole, String decisionRole) {
        this.description = description;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.voBoRole = voBoRole;
        this.decisionRole = decisionRole;
    }
    
    public String getDescription() { return description; }
    public BigDecimal getMinAmount() { return minAmount; }
    public BigDecimal getMaxAmount() { return maxAmount; }
    public String getVoBoRole() { return voBoRole; }
    public String getDecisionRole() { return decisionRole; }
}
```

#### SupplyOrder Actualizado
```java
public class SupplyOrder {
    private final String id;
    private final String code;
    private final ApprovalLevel approvalLevel;  // ⭐ CAMBIO PRINCIPAL
    // ... otros campos
    
    public String getApprovalLevelDescription() {
        return approvalLevel != null ? approvalLevel.getDescription() : null;
    }
    
    // Método para validar si los aprobadores son correctos según el nivel
    public boolean hasCorrectApprovers() {
        if (approvalLevel == null) return false;
        
        // Verificar que existe el aprobador para VoBo
        boolean hasVoBoApprover = approvers.stream()
                .anyMatch(approver -> approver.getUserPosition().equals(approvalLevel.getVoBoRole()));
                
        // Verificar que existe el aprobador para decisión
        boolean hasDecisionApprover = approvers.stream()
                .anyMatch(approver -> approver.getUserPosition().equals(approvalLevel.getDecisionRole()));
                
        return hasVoBoApprover && hasDecisionApprover;
    }
}
```

### 2. Capa de Datos

#### SupplyOrderData Entity
```java
@Entity
@Table(name = "sp_supply_order")
public class SupplyOrderData extends AuditField {
    @Enumerated(EnumType.STRING)
    @Column(name="approval_level", nullable = false, length=30)
    private ApprovalLevel approvalLevel;  // ⭐ CAMBIO
    // ... otros campos
}
```

#### Nueva Entidad: UserApproverData
```java
@Entity
@Table(name = "sp_user_approver")
public class UserApproverData extends AuditField {
    private String userId;
    private String approverUserId;
    private String approverRole; // LIDER, SUBDIRECTOR_A_CARGO, SUBDIRECTOR_ADMINISTRATIVO
    private String approverName;
    private String approverEmail;
}
```

### 3. Capa de Aplicación

#### Nuevos Endpoints
```
GET /api/supply-order/approval-config/levels
GET /api/supply-order/approval-config/user/{userId}/level/{levelCode}
```

#### DTOs de Respuesta
```java
// Para obtener niveles disponibles
public class ApprovalLevelConfigDTO {
    private String code;           // "CUANTIA_SIMPLE_LOGISTICA"
    private String description;    // "Cuantía Simple Logística"
    private BigDecimal minAmount;  // 0
    private BigDecimal maxAmount;  // 5694000
    private String voBoRole;       // ⭐ "LIDER" - ROL REQUERIDO PARA VOBO
    private String decisionRole;   // ⭐ "LIDER" - ROL REQUERIDO PARA DECISIÓN
}

// Para obtener configuración completa
public class ApprovalConfigResponseDTO {
    private ApprovalLevelConfigDTO approvalLevel;
    private UserApproverDTO voBoApprover;      // Usuario específico con rol VoBo
    private UserApproverDTO decisionApprover;  // Usuario específico con rol decisión
}
```

---

## Implementación Detallada

### Paso 1: Crear Enum y Modelo Base
- [ ] Crear `ApprovalLevel` enum con niveles, rangos, **voBoRole y decisionRole**
- [ ] Actualizar `SupplyOrder` para usar enum en lugar de String
- [ ] Agregar métodos helper para descripción, cálculo de monto y **validación de aprobadores**

### Paso 2: Actualizar Entidad de Datos
- [ ] Modificar `SupplyOrderData` para usar enum con `@Enumerated`
- [ ] Crear entidad `UserApproverData` para relaciones usuario-aprobador
- [ ] Crear repositorio `UserApproverDataRepository`

### Paso 3: Actualizar DTOs y Mappers
- [ ] Actualizar `SupplyOrderRequest` para recibir String del enum
- [ ] Actualizar `SupplyOrderResponseDTO` para incluir enum y descripción
- [ ] Modificar todos los mappers para manejar conversión String ↔ Enum

### Paso 4: Crear Endpoints de Configuración
- [ ] Crear `ApprovalConfigController` con endpoints para:
  - Obtener niveles disponibles **con roles requeridos**
  - Obtener aprobadores por usuario y nivel **usando los roles del enum**
- [ ] Crear casos de uso correspondientes
- [ ] Crear DTOs para respuestas de configuración

### Paso 5: Migración de Base de Datos
- [ ] Crear tabla `sp_user_approver` con datos de ejemplo
- [ ] Agregar columna `approval_level` a `sp_supply_order`
- [ ] Migrar datos existentes de `nivel_aprobacion` a `approval_level`
- [ ] Eliminar columna antigua

### Paso 6: Verificación y Ajustes
- [ ] Verificar que generación de códigos OCS-001-2025 siga funcionando
- [ ] Probar endpoints de configuración
- [ ] Validar mapeo completo desde frontend hasta BD

---

## Flujo de Integración Frontend

### 1. Obtener Niveles Disponibles
```javascript
GET /api/supply-order/approval-config/levels

Response:
{
  "data": [
    {
      "code": "CUANTIA_SIMPLE_LOGISTICA",
      "description": "Cuantía Simple Logística",
      "minAmount": 0,
      "maxAmount": 5694000,
      "voBoRole": "LIDER",           // ⭐ FUNDAMENTAL
      "decisionRole": "LIDER"        // ⭐ FUNDAMENTAL
    },
    {
      "code": "CUANTIA_SIMPLE_GENERAL",
      "description": "Cuantía Simple General",
      "minAmount": 0,
      "maxAmount": 5694000,
      "voBoRole": "LIDER",           // ⭐ FUNDAMENTAL
      "decisionRole": "SUBDIRECTOR_A_CARGO"  // ⭐ FUNDAMENTAL
    },
    {
      "code": "MINIMA_CUANTIA",
      "description": "Mínima Cuantía",
      "minAmount": 5694000,
      "maxAmount": 21352500,
      "voBoRole": "SUBDIRECTOR_A_CARGO",      // ⭐ FUNDAMENTAL
      "decisionRole": "SUBDIRECTOR_ADMINISTRATIVO" // ⭐ FUNDAMENTAL
    }
  ]
}
```

### 2. Obtener Aprobadores por Nivel
```javascript
GET /api/supply-order/approval-config/user/user123/level/CUANTIA_SIMPLE_LOGISTICA

Response:
{
  "data": {
    "approvalLevel": {
      "code": "CUANTIA_SIMPLE_LOGISTICA",
      "description": "Cuantía Simple Logística",
      "voBoRole": "LIDER",
      "decisionRole": "LIDER"
    },
    "voBoApprover": {
      "userId": "lider123",
      "name": "Juan Pérez - Líder",
      "email": "juan.perez@empresa.com",
      "role": "LIDER"
    },
    "decisionApprover": {
      "userId": "lider123",
      "name": "Juan Pérez - Líder", 
      "email": "juan.perez@empresa.com",
      "role": "LIDER"
    }
  }
}
```

### 3. Crear Orden con Nivel Seleccionado
```javascript
PUT /api/supply-order/uuid-123
{
  "approvalLevel": "CUANTIA_SIMPLE_LOGISTICA",  // String del enum
  "approvers": [
    // Aprobadores obtenidos del paso anterior
  ]
  // ... otros campos
}
```

---

## Lógica de Funcionamiento con Roles

### Caso de Uso: GetUserApproversUseCase
```java
@Service
public class GetUserApproversUseCase {
    
    public ApprovalConfigResponse execute(String userId, ApprovalLevel approvalLevel) {
        // ⭐ USAR LOS ROLES DEL ENUM para buscar aprobadores
        Optional<UserApproverData> voBoApprover = userApproverRepository
                .findByUserIdAndRole(userId, approvalLevel.getVoBoRole());
                
        Optional<UserApproverData> decisionApprover = userApproverRepository
                .findByUserIdAndRole(userId, approvalLevel.getDecisionRole());
        
        return ApprovalConfigResponse.builder()
                .approvalLevel(approvalLevel)
                .voBoApprover(voBoApprover.orElse(null))
                .decisionApprover(decisionApprover.orElse(null))
                .build();
    }
}
```

### Ejemplo de Validación
```java
// Para CUANTIA_SIMPLE_LOGISTICA
ApprovalLevel level = ApprovalLevel.CUANTIA_SIMPLE_LOGISTICA;
// level.getVoBoRole() = "LIDER"
// level.getDecisionRole() = "LIDER"

// Para MINIMA_CUANTIA  
ApprovalLevel level = ApprovalLevel.MINIMA_CUANTIA;
// level.getVoBoRole() = "SUBDIRECTOR_A_CARGO"
// level.getDecisionRole() = "SUBDIRECTOR_ADMINISTRATIVO"
```

---

## Scripts SQL Requeridos

### V3__approval_level_migration.sql
```sql
-- 1. Crear tabla de aprobadores
CREATE TABLE sp_user_approver (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    approver_user_id VARCHAR(36) NOT NULL,
    approver_role VARCHAR(50) NOT NULL,
    approver_name VARCHAR(150) NOT NULL,
    approver_email VARCHAR(255) NOT NULL,
    active TINYINT(1) DEFAULT 1,
    created_at VARCHAR(20),
    created_by VARCHAR(100),
    UNIQUE KEY uk_user_approver_role (user_id, approver_role)
);

-- 2. Datos de ejemplo
INSERT INTO sp_user_approver VALUES
('uuid-1', 'user123', 'lider123', 'LIDER', 'Juan Pérez - Líder', 'juan.perez@empresa.com', 1, '2025-01-01', 'system'),
('uuid-2', 'user123', 'subdirector123', 'SUBDIRECTOR_A_CARGO', 'María García - Subdirectora', 'maria.garcia@empresa.com', 1, '2025-01-01', 'system'),
('uuid-3', 'user123', 'subdir-admin123', 'SUBDIRECTOR_ADMINISTRATIVO', 'Carlos López - Sub. Admin', 'carlos.lopez@empresa.com', 1, '2025-01-01', 'system');

-- 3. Agregar nueva columna a supply_order
ALTER TABLE sp_supply_order ADD COLUMN approval_level VARCHAR(30);

-- 4. Migrar datos existentes (ajustar según datos reales)
UPDATE sp_supply_order 
SET approval_level = CASE 
    WHEN nivel_aprobacion LIKE '%Logística%' THEN 'CUANTIA_SIMPLE_LOGISTICA'
    WHEN nivel_aprobacion LIKE '%General%' THEN 'CUANTIA_SIMPLE_GENERAL'
    ELSE 'MINIMA_CUANTIA'
END;

-- 5. Hacer NOT NULL la nueva columna
ALTER TABLE sp_supply_order MODIFY COLUMN approval_level VARCHAR(30) NOT NULL;

-- 6. Eliminar columna antigua
ALTER TABLE sp_supply_order DROP COLUMN nivel_aprobacion;
```

---

## Validaciones y Consideraciones

### Validaciones de Negocio
- Validar que el nivel seleccionado coincida con el rango de monto
- Verificar que existan aprobadores asignados para el usuario y nivel
- **Validar roles de aprobadores según el nivel seleccionado usando voBoRole y decisionRole**

### Manejo de Errores
- Nivel de aprobación inválido
- Usuario sin aprobadores asignados **para los roles específicos del nivel**
- Monto fuera del rango permitido para el nivel

### Backward Compatibility
- Migración suave de datos existentes
- Mapeo de valores antiguos a nuevos enums
- Validación de integridad después de migración

---

## Archivos a Modificar/Crear

### Crear Nuevos
- `ApprovalLevel.java` (enum **con voBoRole y decisionRole**)
- `UserApproverData.java` (entidad)
- `UserApproverDataRepository.java`
- `ApprovalConfigController.java`
- `GetApprovalLevelsUseCase.java`
- `GetUserApproversUseCase.java`
- `ApprovalLevelConfigDTO.java` (**con voBoRole y decisionRole**)
- `UserApproverDTO.java`
- `ApprovalConfigResponseDTO.java`
- `V3__approval_level_migration.sql`

### Modificar Existentes
- `SupplyOrder.java` (cambiar String a enum, **agregar validación con roles**)
- `SupplyOrderData.java` (cambiar columna y tipo)
- `SupplyOrderRequest.java` (cambiar nombre campo)
- `SupplyOrderResponseDTO.java` (agregar campos adicionales)
- `SupplyOrderRequestMapper.java` (convertir String a enum)
- `SupplyOrderResponseDTOMapper.java` (mapear enum y descripción)
- `SupplyOrderDataMapper.java` (mapear enum)

---

## Cronograma Sugerido

1. **Día 1**: Crear enum **con todas las propiedades**, actualizar modelo de dominio
2. **Día 2**: Actualizar entidad de datos y crear migración
3. **Día 3**: Crear endpoints de configuración y casos de uso
4. **Día 4**: Actualizar DTOs y mappers existentes
5. **Día 5**: Pruebas y validaciones completas

---

## Notas Importantes

- **Mantener UUID**: El campo `id` sigue siendo UUID, `code` es identificador de negocio
- **Generación de código**: Verificar que OCS-001-2025 siga funcionando
- **Validación frontend**: Frontend debe validar rangos antes de enviar
- **Datos de prueba**: Incluir datos de ejemplo en migración para testing
- **Rollback**: Preparar plan de rollback en caso de issues
- **⭐ FUNDAMENTAL**: Las propiedades `voBoRole` y `decisionRole` son esenciales para el funcionamiento correcto del sistema de aprobaciones 

---

## Frontend - Consideraciones y Implementación

### Flujo de Usuario Detallado

#### 1. Pantalla de Creación de Supply Order
```
[Formulario de Supply Order]
├── Datos básicos (descripción, subdirección, etc.)
├── ⭐ Selector de Nivel de Aprobación
│   ├── Dropdown con niveles disponibles
│   ├── Mostrar rango de montos para cada nivel
│   └── Descripción del nivel seleccionado
├── ⭐ Sección de Aprobadores (dinámica)
│   ├── VoBo Aprobador (auto-asignado según nivel)
│   ├── Decisión Aprobador (auto-asignado según nivel)
│   └── Botón "Refrescar aprobadores" si cambia nivel
├── Detalles de productos
├── Dirección de entrega
└── Botones [Cancelar] [Guardar Borrador] [Enviar]
```

#### 2. Estados de la Aplicación
```typescript
interface ApprovalState {
  // Estados para niveles
  availableLevels: ApprovalLevel[];
  selectedLevel: ApprovalLevel | null;
  loadingLevels: boolean;
  levelsError: string | null;
  
  // Estados para aprobadores
  approvers: ApprovalConfig | null;
  loadingApprovers: boolean;
  approversError: string | null;
  
  // Estados de validación
  isValidLevel: boolean;
  hasValidApprovers: boolean;
  totalAmount: number;
  amountInRange: boolean;
}
```

### Componentes Necesarios

#### 1. ApprovalLevelSelector
```typescript
interface ApprovalLevelSelectorProps {
  levels: ApprovalLevel[];
  selectedLevel: ApprovalLevel | null;
  onLevelChange: (level: ApprovalLevel) => void;
  currentAmount?: number;
  loading?: boolean;
  error?: string;
}

// Funcionalidad:
// - Mostrar dropdown con niveles
// - Filtrar niveles por rango de monto (opcional)
// - Mostrar rangos de monto para cada nivel
// - Highlight del nivel actual
// - Validación en tiempo real
```

#### 2. ApprovalConfigDisplay
```typescript
interface ApprovalConfigDisplayProps {
  config: ApprovalConfig | null;
  loading: boolean;
  error?: string;
  onRefresh?: () => void;
}

// Funcionalidad:
// - Mostrar información del nivel seleccionado
// - Mostrar aprobadores asignados (VoBo y Decisión)
// - Botón para refrescar aprobadores
// - Estados de carga y error
// - Validación de aprobadores disponibles
```

#### 3. AmountRangeValidator
```typescript
interface AmountRangeValidatorProps {
  currentAmount: number;
  selectedLevel: ApprovalLevel | null;
  onValidationChange: (isValid: boolean) => void;
}

// Funcionalidad:
// - Validar monto vs rango del nivel
// - Mostrar alertas si monto está fuera de rango
// - Sugerir cambio de nivel si es necesario
// - Validación en tiempo real
```

### Llamadas a APIs

#### 1. Obtener Niveles Disponibles
```typescript
const useApprovalLevels = () => {
  const [levels, setLevels] = useState<ApprovalLevel[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    fetchApprovalLevels()
      .then(setLevels)
      .catch(err => setError(err.message))
      .finally(() => setLoading(false));
  }, []);

  return { levels, loading, error };
};

// GET /api/supply-order/approval-config/levels
```

#### 2. Obtener Configuración de Aprobadores
```typescript
const useApprovalConfig = (userId: string, levelCode: string) => {
  const [config, setConfig] = useState<ApprovalConfig | null>(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const fetchConfig = useCallback(async () => {
    if (!userId || !levelCode) return;
    
    setLoading(true);
    setError(null);
    
    try {
      const response = await fetch(
        `/api/supply-order/approval-config/user/${userId}/level/${levelCode}`
      );
      const data = await response.json();
      setConfig(data.data);
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }, [userId, levelCode]);

  useEffect(() => {
    fetchConfig();
  }, [fetchConfig]);

  return { config, loading, error, refetch: fetchConfig };
};
```

### Validaciones Frontend

#### 1. Validación de Nivel vs Monto
```typescript
const validateApprovalLevel = (
  amount: number, 
  level: ApprovalLevel
): ValidationResult => {
  if (amount < level.minAmount || amount > level.maxAmount) {
    return {
      isValid: false,
      message: `El monto $${amount.toLocaleString()} está fuera del rango permitido para ${level.description} ($${level.minAmount.toLocaleString()} - $${level.maxAmount.toLocaleString()})`
    };
  }
  return { isValid: true };
};
```

#### 2. Validación de Aprobadores
```typescript
const validateApprovers = (config: ApprovalConfig): ValidationResult => {
  if (!config.voBoApprover) {
    return {
      isValid: false,
      message: `No hay aprobador asignado para VoBo (${config.approvalLevel.voBoRole})`
    };
  }
  
  if (!config.decisionApprover) {
    return {
      isValid: false,
      message: `No hay aprobador asignado para Decisión (${config.approvalLevel.decisionRole})`
    };
  }
  
  return { isValid: true };
};
```

### Manejo de Errores

#### 1. Errores de API
```typescript
const handleApiError = (error: ApiError) => {
  switch (error.status) {
    case 400:
      return "Nivel de aprobación inválido";
    case 404:
      return "No se encontraron aprobadores asignados";
    case 500:
      return "Error interno del servidor";
    default:
      return "Error inesperado. Intente nuevamente.";
  }
};
```

#### 2. Estados de Error
```typescript
interface ErrorState {
  levelsError: string | null;
  approversError: string | null;
  validationError: string | null;
  submitError: string | null;
}
```

### UX/UI Considerations

#### 1. Loading States
- Skeleton loader para niveles de aprobación
- Spinner para aprobadores
- Disable form mientras carga

#### 2. Visual Feedback
- Highlight del nivel seleccionado
- Iconos para VoBo vs Decisión
- Colores para validación (verde/rojo)
- Badges para rangos de monto

#### 3. Responsive Design
- Mobile-first approach
- Dropdown adaptativo
- Cards para aprobadores en mobile

### Flujo de Navegación

#### 1. Flujo Exitoso
```
1. Usuario entra a crear Supply Order
2. Sistema carga niveles disponibles
3. Usuario selecciona nivel
4. Sistema carga aprobadores para ese nivel
5. Usuario completa resto del formulario
6. Sistema valida monto vs nivel
7. Usuario envía formulario
8. Sistema crea la orden con código OCS-001-2025
```

#### 2. Flujo con Errores
```
1. Error cargando niveles → Mostrar retry
2. Error cargando aprobadores → Mostrar retry específico
3. Monto fuera de rango → Sugerir cambio de nivel
4. Sin aprobadores → Mostrar mensaje de contacto a admin
5. Error en envío → Permitir reintento
```

### Integraciones Requeridas

#### 1. APIs Backend
- `/api/supply-order/approval-config/levels`
- `/api/supply-order/approval-config/user/{userId}/level/{levelCode}`
- `/api/supply-order/{id}` (PUT para crear)

#### 2. Estados Compartidos
- Usuario actual (para buscar aprobadores)
- Datos del formulario
- Estado de validación global

### Testing Frontend

#### 1. Unit Tests
- Componentes de selección de nivel
- Validaciones de monto
- Formateo de números
- Manejo de errores

#### 2. Integration Tests
- Flujo completo de creación
- Cambio de niveles
- Validación de aprobadores
- Envío de formulario

#### 3. E2E Tests
- Flujo completo desde login hasta creación
- Diferentes niveles de aprobación
- Manejo de errores de red
- Responsive en diferentes dispositivos

### Datos de Prueba Frontend

#### 1. Mock Data
```typescript
const mockApprovalLevels: ApprovalLevel[] = [
  {
    code: "CUANTIA_SIMPLE_LOGISTICA",
    description: "Cuantía Simple Logística",
    minAmount: 0,
    maxAmount: 5694000,
    voBoRole: "LIDER",
    decisionRole: "LIDER"
  },
  // ... otros niveles
];

const mockApprovalConfig: ApprovalConfig = {
  approvalLevel: mockApprovalLevels[0],
  voBoApprover: {
    userId: "lider123",
    name: "Juan Pérez - Líder",
    email: "juan.perez@empresa.com",
    role: "LIDER"
  },
  decisionApprover: {
    userId: "lider123",
    name: "Juan Pérez - Líder",
    email: "juan.perez@empresa.com",
    role: "LIDER"
  }
};
```

### Checklist Frontend

#### Antes de Desarrollo
- [ ] Definir arquitectura de estados (Redux/Context)
- [ ] Establecer convenciones de naming
- [ ] Configurar tipos TypeScript
- [ ] Preparar componentes base (inputs, buttons, etc.)

#### Durante Desarrollo
- [ ] Implementar componentes paso a paso
- [ ] Validar con datos mock primero
- [ ] Integrar con APIs reales
- [ ] Agregar manejo de errores
- [ ] Implementar loading states

#### Después de Desarrollo
- [ ] Tests unitarios y de integración
- [ ] Validación con diferentes usuarios
- [ ] Pruebas de responsive
- [ ] Optimización de performance
- [ ] Documentación de componentes

--- 