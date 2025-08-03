# 🚀 Prompt para Ejecutar Plan de Desarrollo SupplyPlan

## 📋 Instrucción Principal

```
Ejecuta el plan de desarrollo del módulo SupplyPlan que está definido en .task/PLAN_MODULO_SUPPLY_PLAN.md. 

Este plan implementa la integración entre SupplyOrder y SupplyPlan, reemplazando la relación actual con SupplyOrderProject por SupplyOrderPlanItem.

Sigue las fases secuencialmente, ejecutando los tests correspondientes después de cada cambio para evitar regresiones.
```

## 🎯 Contexto del Proyecto

**Proyecto:** datacom-backend
**Ubicación:** `/c%3A/Users/enarv/IdeaProjects/datacom-backend`
**Arquitectura:** Clean Architecture con dominio, use cases, infraestructura y entry points
**Framework:** Spring Boot con Gradle

## 📊 Estado Actual vs Deseado

### **Estado Actual:**
- SupplyOrder → SupplyOrderProject (array)
- Validaciones contra Project (fechas, montos)
- Control de presupuesto por Project

### **Estado Deseado:**
- SupplyOrder → SupplyOrderPlanItem (array)
- Validaciones contra SupplyPlanItem (fechas, montos)
- Control de presupuesto por SupplyPlanItem

## 🔄 Cambios Principales Analizados

1. **SupplyOrder.java**: Reemplazar `List<SupplyOrderProject> projects` por `List<SupplyOrderPlanItem> planItems`
2. **CreateSupplyOrderUseCase.java**: 
   - Agregar `SupplyPlanRepository` como dependencia
   - Reemplazar validaciones de Project por SupplyPlanItem
   - Agregar método `updatePlanItemBudgets()` que SUMA al usedBudget
3. **Validaciones**: Porcentajes, presupuesto disponible, fechas válidas del plan
4. **Tests**: Modificar existentes + crear nuevos para SupplyPlan

## 🧪 Estrategia de Testing

### **Fases de Testing:**
1. **FASE 1**: Ejecutar tests existentes (baseline)
2. **FASE 2**: Ejecutar tests modificados
3. **FASE 3**: Ejecutar tests nuevos
4. **FASE 4**: Suite completa

### **Comandos de Testing:**
```bash
# Tests existentes
./gradlew test --tests "*CreateSupplyOrderUseCaseTest*"
./gradlew test --tests "*SupplyOrderTest*"
./gradlew test --tests "*SupplyOrderFactoryTest*"

# Tests modificados
./gradlew test --tests "*CreateSupplyOrderUseCaseTest*" --info

# Tests nuevos
./gradlew test --tests "*SupplyPlan*" --info

# Suite completa
./gradlew test --info
```

## 📝 Estructura de Archivos a Crear/Modificar

### **Nuevos Archivos:**
```
src/main/java/co/com/datacom/domain/models/supplyplan/
├── SupplyPlan.java
├── SupplyPlanItem.java
├── SupplyPlanStatus.java
└── gateway/
    └── SupplyPlanRepository.java

src/main/java/co/com/datacom/domain/models/supplyorder/
└── SupplyOrderPlanItem.java

src/main/java/co/com/datacom/domain/usecase/supplyplan/
├── CreateSupplyPlanUseCase.java
├── ManageSupplyPlanItemsUseCase.java
├── LinkSupplyOrderToPlanUseCase.java
├── GetSupplyPlansUseCase.java
├── UpdateSupplyPlanUseCase.java
└── DeleteSupplyPlanUseCase.java

src/main/java/co/com/datacom/infrastructure/entryPoint/web/supplyplan/
├── SupplyPlanController.java
├── SupplyPlanItemsController.java
└── dto/
    ├── SupplyPlanRequestDTO.java
    ├── SupplyPlanResponseDTO.java
    ├── SupplyPlanItemRequestDTO.java
    └── SupplyPlanItemResponseDTO.java
```

### **Archivos a Modificar:**
```
src/main/java/co/com/datacom/domain/models/supplyorder/SupplyOrder.java
src/main/java/co/com/datacom/domain/usecase/supplyorder/CreateSupplyOrderUseCase.java
src/main/java/co/com/datacom/config/UseCaseConfig.java
```

## 🎯 Criterios de Aceptación

### **Funcionalidad:**
- [ ] SupplyOrder puede vincularse a múltiples SupplyPlanItem
- [ ] Las validaciones de presupuesto funcionan correctamente
- [ ] Las validaciones de fechas funcionan correctamente
- [ ] El presupuesto se actualiza automáticamente al crear SupplyOrder
- [ ] Los porcentajes de SupplyOrderPlanItem suman 100%

### **Tests:**
- [ ] Todos los tests existentes pasan (sin regresiones)
- [ ] Cobertura de tests > 80% para nuevos componentes
- [ ] Tests de edge cases cubiertos

## 🚨 Puntos Críticos

1. **Presupuesto**: El método `updatePlanItemBudgets()` debe SUMAR al usedBudget (restar del disponible)
2. **Validaciones**: Reemplazar completamente las validaciones de Project por SupplyPlanItem
3. **Tests**: No introducir regresiones en funcionalidad existente
4. **Configuración**: Actualizar UseCaseConfig con nuevos beans

## 🔍 Validaciones Específicas

### **SupplyPlanItem:**
- `canAllocateAmount(BigDecimal amount)` - Verificar presupuesto disponible
- `isDateInValidPeriod(LocalDate date)` - Verificar fechas válidas
- `isActive()` - Verificar que esté activo

### **CreateSupplyOrderUseCase:**
- `isPlanItemsPercentValid()` - Suma debe ser 100%
- `isValidPlanItem()` - Validar presupuesto y fechas
- `updatePlanItemBudgets()` - Actualizar presupuesto usado

## 📞 Información de Contacto

- **Plan Original**: `.task/PLAN_MODULO_SUPPLY_PLAN.md`
- **Fecha de Análisis**: [Fecha actual]
- **Contexto**: Integración SupplyOrder con SupplyPlan para control presupuestal

---

## 🚀 Prompt Final para Mañana

```
Hola, necesito que ejecutes el plan de desarrollo del módulo SupplyPlan que está en .task/PLAN_MODULO_SUPPLY_PLAN.md.

Contexto: Estamos reemplazando la relación SupplyOrder → SupplyOrderProject por SupplyOrder → SupplyOrderPlanItem para implementar control presupuestal basado en planes de abastecimiento.

Por favor:
1. Lee el plan completo en .task/PLAN_MODULO_SUPPLY_PLAN.md
2. Sigue las fases secuencialmente
3. Ejecuta los tests después de cada cambio para evitar regresiones
4. Implementa primero los modelos de dominio, luego use cases, luego infraestructura
5. Modifica los tests existentes y crea los nuevos según el plan
6. Valida que no se introduzcan regresiones

El plan incluye todos los detalles técnicos, ubicaciones de archivos y comandos de testing necesarios.
``` 