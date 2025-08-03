# 📋 Plan de Desarrollo: Módulo SupplyPlan con Integración SupplyOrder

## 🎯 Objetivo
Implementar el módulo completo de **SupplyPlan** que permita gestionar planes de abastecimiento y su integración con **SupplyOrder**, reemplazando la relación actual con **SupplyOrderProject** por **SupplyOrderPlanItem**.

## 📊 Estado Actual vs Estado Deseado

### Estado Actual:
- SupplyOrder → SupplyOrderProject (array)
- Validaciones contra Project (fechas, montos)
- Control de presupuesto por Project

### Estado Deseado:
- SupplyOrder → SupplyOrderPlanItem (array)
- Validaciones contra SupplyPlanItem (fechas, montos)
- Control de presupuesto por SupplyPlanItem

## 🏗️ Fases de Desarrollo

### **FASE 1: Creación de Modelos de Dominio**
- [ ] Crear `SupplyPlan` domain model
- [ ] Crear `SupplyPlanItem` domain model
- [ ] Crear `SupplyPlanStatus` enum
- [ ] Crear `SupplyOrderPlanItem` domain model
- [ ] Crear `SupplyPlanRepository` gateway interface

### **FASE 2: Implementación de Use Cases**
- [ ] Crear `CreateSupplyPlanUseCase`
- [ ] Crear `ManageSupplyPlanItemsUseCase`
- [ ] Crear `LinkSupplyOrderToPlanUseCase`
- [ ] Crear `GetSupplyPlansUseCase`
- [ ] Crear `UpdateSupplyPlanUseCase`
- [ ] Crear `DeleteSupplyPlanUseCase`

### **FASE 3: Modificación de SupplyOrder**
- [ ] Modificar `SupplyOrder` domain model (reemplazar projects por planItems)
- [ ] Modificar `CreateSupplyOrderUseCase` (nuevas validaciones)
- [ ] Modificar `SupplyOrderFactory` (nuevas validaciones)

### **FASE 4: Implementación de Infraestructura**
- [ ] Crear `SupplyPlanData` entity
- [ ] Crear `SupplyPlanItemData` entity
- [ ] Crear `SupplyOrderPlanItemData` entity
- [ ] Crear `SupplyPlanDataRepository` adapter
- [ ] Crear mappers correspondientes

### **FASE 5: Implementación de Controllers y DTOs**
- [ ] Crear `SupplyPlanController`
- [ ] Crear `SupplyPlanItemsController`
- [ ] Crear DTOs de request/response
- [ ] Crear mappers DTO ↔ Domain

### **FASE 6: Configuración y Testing**
- [ ] Actualizar `UseCaseConfig`
- [ ] Crear tests unitarios
- [ ] Modificar tests existentes
- [ ] Ejecutar suite completa de tests

## 🧪 Plan de Testing

### **6.1 Modificación de Tests Existentes**

#### **6.1.1 CreateSupplyOrderUseCaseTest**
```java
// CAMBIOS NECESARIOS:
// 1. Agregar mock de SupplyPlanRepository
@Mock
private SupplyPlanRepository supplyPlanRepository;

// 2. Reemplazar tests de Project por SupplyPlanItem
// 3. Actualizar validaciones de porcentajes
// 4. Agregar tests de actualización de presupuesto
```

#### **6.1.2 SupplyOrderTest**
```java
// CAMBIOS NECESARIOS:
// 1. Reemplazar tests de projects por planItems
// 2. Actualizar tests de validación de aprobadores
// 3. Agregar tests de cálculo de totales
```

#### **6.1.3 SupplyOrderFactoryTest**
```java
// CAMBIOS NECESARIOS:
// 1. Actualizar validaciones de campos requeridos
// 2. Agregar validaciones para planItems
```

### **6.2 Nuevos Tests a Crear**

#### **6.2.1 SupplyPlan Domain Tests**
- [ ] `SupplyPlanTest.java` - Validaciones de dominio
- [ ] `SupplyPlanItemTest.java` - Validaciones de items
- [ ] `SupplyOrderPlanItemTest.java` - Validaciones de relación

#### **6.2.2 SupplyPlan Use Cases Tests**
- [ ] `CreateSupplyPlanUseCaseTest.java`
- [ ] `ManageSupplyPlanItemsUseCaseTest.java`
- [ ] `LinkSupplyOrderToPlanUseCaseTest.java`
- [ ] `GetSupplyPlansUseCaseTest.java`

#### **6.2.3 SupplyPlan Controller Tests**
- [ ] `SupplyPlanControllerTest.java`
- [ ] `SupplyPlanItemsControllerTest.java`

#### **6.2.4 Integration Tests**
- [ ] `SupplyOrderWithPlanIntegrationTest.java`
- [ ] `BudgetManagementIntegrationTest.java`

## 📝 Instrucciones Detalladas de Implementación

### **PASO 1: Crear Modelos de Dominio**

#### **1.1 SupplyPlan.java**
```java
// Ubicación: src/main/java/co/com/datacom/domain/models/supplyplan/SupplyPlan.java
// Crear con los campos y métodos especificados en la propuesta
```

#### **1.2 SupplyPlanItem.java**
```java
// Ubicación: src/main/java/co/com/datacom/domain/models/supplyplan/SupplyPlanItem.java
// Incluir validaciones de fechas y presupuesto
```

#### **1.3 SupplyOrderPlanItem.java**
```java
// Ubicación: src/main/java/co/com/datacom/domain/models/supplyorder/SupplyOrderPlanItem.java
// Reemplaza la funcionalidad de SupplyOrderProject
```

### **PASO 2: Modificar SupplyOrder**

#### **2.1 Actualizar SupplyOrder.java**
```java
// Cambios:
// 1. Reemplazar List<SupplyOrderProject> projects por List<SupplyOrderPlanItem> planItems
// 2. Agregar método isLinkedToPlan()
// 3. Agregar método getTotalPlanAllocatedAmount()
// 4. Actualizar método calculateTotal()
```

#### **2.2 Actualizar CreateSupplyOrderUseCase.java**
```java
// Cambios:
// 1. Agregar SupplyPlanRepository como dependencia
// 2. Reemplazar validaciones de Project por SupplyPlanItem
// 3. Agregar método updatePlanItemBudgets()
// 4. Actualizar método validateOrder()
```

### **PASO 3: Crear Tests Unitarios**

#### **3.1 Modificar CreateSupplyOrderUseCaseTest.java**
```java
// Cambios necesarios:
// 1. Agregar @Mock private SupplyPlanRepository supplyPlanRepository;
// 2. Reemplazar tests de Project por SupplyPlanItem
// 3. Actualizar setUp() con datos de SupplyPlanItem
// 4. Agregar tests de actualización de presupuesto
// 5. Agregar tests de validación de fechas del plan
```

#### **3.2 Crear SupplyPlanTest.java**
```java
// Tests a incluir:
// 1. Validación de presupuesto disponible
// 2. Validación de fechas válidas
// 3. Validación de estado activo
// 4. Cálculo de porcentaje de utilización
```

#### **3.3 Crear CreateSupplyPlanUseCaseTest.java**
```java
// Tests a incluir:
// 1. Creación exitosa de plan
// 2. Validaciones de campos requeridos
// 3. Manejo de errores de repositorio
// 4. Validaciones de negocio
```

### **PASO 4: Implementar Infraestructura**

#### **4.1 Crear Entidades JPA**
```java
// SupplyPlanData.java
// SupplyPlanItemData.java
// SupplyOrderPlanItemData.java
```

#### **4.2 Crear Repositorios**
```java
// SupplyPlanDataRepository.java
// SupplyPlanItemDataRepository.java
```

#### **4.3 Crear Mappers**
```java
// SupplyPlanDataMapper.java
// SupplyPlanItemDataMapper.java
// SupplyOrderPlanItemDataMapper.java
```

### **PASO 5: Implementar Controllers**

#### **5.1 SupplyPlanController.java**
```java
// Endpoints:
// POST /api/supply-plans
// GET /api/supply-plans/owner/{ownerId}
// GET /api/supply-plans/year/{year}
// GET /api/supply-plans/{planId}
// PUT /api/supply-plans/{planId}
// DELETE /api/supply-plans/{planId}
```

#### **5.2 SupplyPlanItemsController.java**
```java
// Endpoints:
// POST /api/supply-plans/{planId}/items
// GET /api/supply-plans/{planId}/items
// PUT /api/supply-plans/{planId}/items/{itemId}
// DELETE /api/supply-plans/{planId}/items/{itemId}
```

### **PASO 6: Configuración**

#### **6.1 Actualizar UseCaseConfig.java**
```java
// Agregar beans:
// - CreateSupplyPlanUseCase
// - ManageSupplyPlanItemsUseCase
// - LinkSupplyOrderToPlanUseCase
// - GetSupplyPlansUseCase
// - UpdateSupplyPlanUseCase
// - DeleteSupplyPlanUseCase
```

#### **6.2 Actualizar build.gradle**
```java
// Verificar que Apache POI esté configurado:
// implementation("org.apache.poi:poi:5.4.0")
// implementation("org.apache.poi:poi-ooxml:5.4.0")
```

## 🧪 Plan de Ejecución de Tests

### **FASE 1: Tests Existentes (Validación de Regresión)**
```bash
# Ejecutar tests existentes para establecer baseline
./gradlew test --tests "*CreateSupplyOrderUseCaseTest*"
./gradlew test --tests "*SupplyOrderTest*"
./gradlew test --tests "*SupplyOrderFactoryTest*"
./gradlew test --tests "*SupplyOrderDetailTest*"
```

### **FASE 2: Tests Modificados**
```bash
# Ejecutar tests modificados
./gradlew test --tests "*CreateSupplyOrderUseCaseTest*" --info
./gradlew test --tests "*SupplyOrderTest*" --info
```

### **FASE 3: Tests Nuevos**
```bash
# Ejecutar tests nuevos del módulo SupplyPlan
./gradlew test --tests "*SupplyPlan*" --info
./gradlew test --tests "*SupplyOrderPlanItem*" --info
```

### **FASE 4: Tests de Integración**
```bash
# Ejecutar tests de integración
./gradlew test --tests "*Integration*" --info
```

### **FASE 5: Suite Completa**
```bash
# Ejecutar toda la suite de tests
./gradlew test --info
./gradlew test --tests "*" --info
```

## 🔍 Criterios de Aceptación

### **Funcionalidad**
- [ ] SupplyOrder puede vincularse a múltiples SupplyPlanItem
- [ ] Las validaciones de presupuesto funcionan correctamente
- [ ] Las validaciones de fechas funcionan correctamente
- [ ] El presupuesto se actualiza automáticamente al crear SupplyOrder
- [ ] Los porcentajes de SupplyOrderPlanItem suman 100%

### **Tests**
- [ ] Todos los tests existentes pasan (sin regresiones)
- [ ] Cobertura de tests > 80% para nuevos componentes
- [ ] Tests de edge cases cubiertos
- [ ] Tests de integración funcionando

### **Calidad**
- [ ] Código sigue patrones del proyecto
- [ ] Documentación actualizada
- [ ] Logs apropiados implementados
- [ ] Manejo de errores robusto

## 🚨 Riesgos y Mitigaciones

### **Riesgo 1: Regresiones en funcionalidad existente**
**Mitigación:** Ejecutar tests existentes después de cada cambio

### **Riesgo 2: Problemas de rendimiento con validaciones**
**Mitigación:** Implementar validaciones eficientes y cache cuando sea posible

### **Riesgo 3: Inconsistencias en base de datos**
**Mitigación:** Usar transacciones y validaciones de integridad

## 📊 Métricas de Éxito

- [ ] 100% de tests existentes pasando
- [ ] 0 regresiones introducidas
- [ ] Cobertura de tests > 80% para nuevos componentes
- [ ] Tiempo de ejecución de tests < 2 minutos
- [ ] 0 errores de compilación
- [ ] 0 warnings críticos

## 🔄 Flujo de Trabajo Recomendado

1. **Crear rama feature**: `feature/supply-plan-module`
2. **Implementar por fases**: Seguir el orden establecido
3. **Tests continuos**: Ejecutar tests después de cada cambio
4. **Code review**: Revisar cada fase antes de continuar
5. **Integración**: Merge a develop solo cuando todos los tests pasen

## 📞 Puntos de Contacto

- **Desarrollador Principal**: [Tu nombre]
- **Fecha de Inicio**: [Fecha]
- **Fecha Estimada de Finalización**: [Fecha + 2 semanas]
- **Revisores**: [Lista de revisores]

---

**Nota**: Este plan debe ser ejecutado secuencialmente, validando cada fase antes de continuar con la siguiente. Los tests son críticos para mantener la estabilidad del sistema en producción. 