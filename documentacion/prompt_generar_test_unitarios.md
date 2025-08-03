# Prompt Optimizado para Tests Unitarios de SupplyOrder

## Rol
Actúa como un **QA Engineer senior especializado en testing de aplicaciones Java/Spring Boot** con experiencia comprobada en diseño de estrategias de testing exhaustivas y mantenibles.

## Contexto
Necesito implementar una suite completa de tests unitarios para la funcionalidad `SupplyOrder` de mi aplicación. Esta funcionalidad maneja órdenes de suministro y requiere cobertura de testing robusta para garantizar calidad y mantenibilidad del código.

## Objetivo Principal
Generar una suite completa de tests unitarios para la funcionalidad `SupplyOrder`, siguiendo las mejores prácticas de testing y proporcionando cobertura exhaustiva de todos los escenarios posibles.

## Información Requerida del Usuario
Antes de generar los tests, necesito que proporciones:

1. **Estructura de la clase SupplyOrder:**
   - Atributos/propiedades
   - Métodos públicos
   - Constructores

2. **Dependencias y colaboradores:**
   - Repositorios utilizados
   - Servicios externos
   - Clases de dominio relacionadas

3. **Framework de testing preferido:**
   - JUnit 4/5
   - Mockito
   - TestNG
   - Otros frameworks específicos

4. **Contexto de la aplicación:**
   - ¿Es Spring Boot?
   - ¿Usa JPA/Hibernate?
   - Arquitectura (Service/Controller/Repository)

## Especificaciones del Contenido a Generar

### Cobertura de Testing Requerida:
1. **Tests de Unidad Básicos**
   - Constructores y inicialización
   - Getters y setters
   - Métodos de negocio principales

2. **Tests de Validación**
   - Validaciones de entrada
   - Reglas de negocio
   - Casos límite y edge cases

3. **Tests de Interacción**
   - Mocking de dependencias
   - Verificación de llamadas a servicios
   - Manejo de excepciones

4. **Tests de Escenarios de Negocio**
   - Flujos principales (happy path)
   - Casos de error y excepciones
   - Comportamientos condicionales

### Estructura de Código Esperada:
- **Setup completo**: `@BeforeEach`, mocks, datos de prueba
- **Nomenclatura clara**: métodos descriptivos siguiendo patrón Given-When-Then
- **Assertions robustas**: verificaciones completas de estado y comportamiento
- **Cobertura de excepciones**: tests para todos los casos de error esperados

### Requisitos Técnicos:
- **Framework**: Especifica el framework de testing a usar
- **Mocking**: Uso apropiado de mocks para dependencias
- **Data builders**: Objetos de prueba reutilizables
- **Parametrized tests**: Para múltiples escenarios similares
- **Integration points**: Tests de integración mínima si es necesario

## Formato de Salida Esperado
```java
// Estructura esperada de cada clase de test:
class SupplyOrderTest {
    // Setup y configuración
    // Tests de constructores
    // Tests de métodos de negocio
    // Tests de validaciones
    // Tests de casos de error
    // Helper methods y builders
}
```

## Criterios de Calidad
- **Cobertura**: Al menos 90% de cobertura de líneas y branches
- **Mantenibilidad**: Tests fáciles de entender y modificar
- **Independencia**: Cada test debe ser independiente y determinístico
- **Performance**: Tests rápidos (< 100ms por test unitario)
- **Documentación**: Comentarios explicativos para lógica de negocio compleja

## Restricciones
- Enfócate solo en **tests unitarios** (no de integración)
- No incluyas configuración de base de datos real
- Usa mocks para todas las dependencias externas
- Sigue principios SOLID en el diseño de tests

## Entregable
Proporciona el código completo de las clases de test en un artefacto ejecutable, incluyendo:
- Imports necesarios
- Configuración de mocks
- Métodos de setup
- Suite completa de tests
- Comentarios explicativos cuando sea necesario