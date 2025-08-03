# Suite de Tests Unitarios - Funcionalidad SupplyOrder

## 📋 Resumen

Esta suite de tests unitarios proporciona cobertura exhaustiva para la funcionalidad `SupplyOrder` del proyecto DATACOM Backend, siguiendo las mejores prácticas de testing y garantizando la calidad del código.

## 🗂️ Estructura de Tests

### Tests Creados

| **Clase de Test** | **Clase Bajo Prueba** | **Propósito** | **Tests** |
|-------------------|------------------------|---------------|-----------|
| `SupplyOrderTest` | `SupplyOrder` | Métodos de negocio y validaciones del modelo de dominio | 45+ tests |
| `CreateSupplyOrderUseCaseTest` | `CreateSupplyOrderUseCase` | Lógica de creación y validaciones del caso de uso | 35+ tests |
| `SupplyOrderFactoryTest` | `SupplyOrderFactory` | Validaciones de campos requeridos del factory | 20+ tests |
| `SupplyOrderDetailTest` | `SupplyOrderDetail` | Cálculos de totales y validaciones básicas | 25+ tests |
| `ApprovalLevelTest` | `ApprovalLevel` | Validaciones de rangos de monto y lógica del enum | 30+ tests |
| `SupplyOrderTestDataBuilder` | N/A | Builder de datos de prueba reutilizables | Helper class |

### Cobertura por Categoría

#### 🎯 **SupplyOrderTest**
- ✅ Constructor y Builder
- ✅ Descripción de nivel de aprobación
- ✅ Validación de aprobadores correctos
- ✅ Cálculo de totales
- ✅ Validación de monto vs nivel
- ✅ Enum SupplyOrderState
- ✅ Tests de integración

#### 🎯 **CreateSupplyOrderUseCaseTest**
- ✅ Creación exitosa
- ✅ Validaciones de porcentajes de proyectos
- ✅ Validaciones de fondos de proyectos
- ✅ Validaciones de fechas de entrega
- ✅ Validaciones del factory
- ✅ Casos complejos y edge cases
- ✅ Manejo de errores

#### 🎯 **SupplyOrderFactoryTest**
- ✅ Validación de campos requeridos
- ✅ Validación de colecciones nulas
- ✅ Casos límite
- ✅ Validaciones de cadenas vacías

#### 🎯 **SupplyOrderDetailTest**
- ✅ Cálculo de totales
- ✅ Manejo de decimales
- ✅ Casos extremos (negativos, ceros)
- ✅ Precisión de BigDecimal
- ✅ Igualdad y hash

#### 🎯 **ApprovalLevelTest**
- ✅ Propiedades del enum
- ✅ Validación de rangos de monto
- ✅ Búsqueda por monto
- ✅ Lógica de negocio
- ✅ Asignación de roles

## 🚀 Cómo Ejecutar los Tests

### Ejecutar Todos los Tests de SupplyOrder
```bash
# Ejecutar todos los tests de la funcionalidad SupplyOrder
./gradlew test --tests "*supplyorder*"

# Ejecutar con reporte de cobertura
./gradlew test jacocoTestReport --tests "*supplyorder*"
```

### Ejecutar Tests Específicos
```bash
# Test del modelo principal
./gradlew test --tests "SupplyOrderTest"

# Test del caso de uso
./gradlew test --tests "CreateSupplyOrderUseCaseTest"

# Test del factory
./gradlew test --tests "SupplyOrderFactoryTest"

# Test de detalles
./gradlew test --tests "SupplyOrderDetailTest"

# Test del enum
./gradlew test --tests "ApprovalLevelTest"
```

### Ejecutar Tests por Categoría
```bash
# Tests de validación
./gradlew test --tests "*Validation*"

# Tests de cálculos
./gradlew test --tests "*Calculate*"

# Tests de casos límite
./gradlew test --tests "*EdgeCase*"

# Tests de lógica de negocio
./gradlew test --tests "*BusinessLogic*"
```

## 📊 Métricas de Calidad

### Objetivos de Cobertura
- **Cobertura de Líneas**: > 95%
- **Cobertura de Branches**: > 90%
- **Cobertura de Métodos**: 100%

### Características de Calidad
- ✅ **Independencia**: Cada test es independiente y determinístico
- ✅ **Mantenibilidad**: Uso de builders y datos de prueba reutilizables
- ✅ **Legibilidad**: Nomenclatura clara siguiendo patrón Given-When-Then
- ✅ **Performance**: Tests rápidos (< 100ms por test unitario)
- ✅ **Exhaustividad**: Cobertura de happy paths, edge cases y error cases

## 🛠️ Herramientas y Framework

### Stack de Testing
- **JUnit 5**: Framework de testing principal
- **Mockito**: Mocking de dependencias
- **AssertJ**: Assertions fluidas y expresivas
- **Parametrized Tests**: Tests con múltiples escenarios

### Patrones Utilizados
- **Test Data Builder**: Para creación de objetos de prueba
- **Given-When-Then**: Estructura clara de tests
- **Nested Tests**: Organización jerárquica
- **Parametrized Tests**: Reutilización de lógica de test

## 📋 Casos de Uso Cubiertos

### Escenarios de Negocio
1. **Órdenes de Cuantía Simple Logística**
   - Monto: $0 - $5,694,000
   - Aprobador: LIDER (VoBo y Decisión)

2. **Órdenes de Cuantía Simple General**
   - Monto: $0 - $5,694,000
   - Aprobadores: LIDER (VoBo) + SUBDIRECTOR_A_CARGO (Decisión)

3. **Órdenes de Mínima Cuantía**
   - Monto: $5,694,000 - $21,352,500
   - Aprobadores: SUBDIRECTOR_A_CARGO (VoBo) + SUBDIRECTOR_ADMINISTRATIVO (Decisión)

### Edge Cases Importantes
- ✅ Montos exactos en límites de rangos
- ✅ Proyectos con fechas límite
- ✅ Validación de suma de porcentajes (100%)
- ✅ Órdenes con múltiples proyectos
- ✅ Fondos insuficientes en proyectos
- ✅ Campos requeridos faltantes

## 🔍 Ejemplos de Uso

### Crear Datos de Prueba
```java
// Usar el Test Data Builder
SupplyOrder order = SupplyOrderTestDataBuilder.aSupplyOrder()
    .withId("SO-TEST-001")
    .withDescription("Test Order")
    .withApprovalLevel(ApprovalLevel.CUANTIA_SIMPLE_GENERAL)
    .withDetails(SupplyOrderTestDataBuilder.createHighValueDetails())
    .build();

// Usar métodos de conveniencia
SupplyOrder validOrder = SupplyOrderTestDataBuilder.createValidSupplyOrder();
SupplyOrder minimaCuantiaOrder = SupplyOrderTestDataBuilder.createMinimaCuantiaSupplyOrder();
```

### Ejecutar Validaciones
```java
@Test
void shouldValidateApprovalLevel() {
    // Given
    SupplyOrder order = SupplyOrderTestDataBuilder.createValidSupplyOrder();
    
    // When
    boolean isValid = order.isAmountValidForLevel();
    boolean hasCorrectApprovers = order.hasCorrectApprovers();
    
    // Then
    assertThat(isValid).isTrue();
    assertThat(hasCorrectApprovers).isTrue();
}
```

## 🐛 Troubleshooting

### Problemas Comunes

#### Tests Fallan por Configuración
```bash
# Verificar que las dependencias estén correctas
./gradlew dependencies --configuration testRuntimeClasspath

# Limpiar y recompilar
./gradlew clean test
```

#### Problemas de Mocking
```java
// Verificar que los mocks están configurados correctamente
@ExtendWith(MockitoExtension.class)
class TestClass {
    @Mock
    private Dependency dependency;
    
    @InjectMocks
    private ClassUnderTest classUnderTest;
}
```

#### Datos de Prueba Inconsistentes
```java
// Usar el TestDataBuilder para datos consistentes
SupplyOrder order = SupplyOrderTestDataBuilder.createValidSupplyOrder();
// En lugar de crear objetos manualmente
```

## 📈 Próximos Pasos

### Mejoras Planificadas
1. **Tests de Performance**: Benchmarking de métodos críticos
2. **Tests de Concurrencia**: Validar thread-safety
3. **Tests de Integración**: Con base de datos real
4. **Mutation Testing**: Validar calidad de tests

### Expansión de Cobertura
- **Otros Use Cases**: ApproveSupplyOrderUseCase, RejectSupplyOrderUseCase
- **Controladores**: Tests de API endpoints
- **Mappers**: Tests de conversión DTO ↔ Domain

## 📞 Soporte

Para dudas sobre los tests:
1. Revisar esta documentación
2. Analizar ejemplos en `SupplyOrderTestDataBuilder`
3. Consultar la documentación de onboarding del proyecto
4. Contactar al equipo de QA o Tech Lead

---

*📅 Última actualización: Diciembre 2024*  
*👨‍💻 Mantenido por: DATACOM Backend Team* 