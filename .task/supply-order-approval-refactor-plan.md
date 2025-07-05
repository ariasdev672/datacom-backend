# Plan de Trabajo: Implementación del Campo rejectionReason en SupplyOrderApprover

## Resumen del Proyecto
Agregar la funcionalidad para registrar el motivo de rechazo cuando un aprobador rechaza una solicitud de abastecimiento (Supply Order). Esta funcionalidad incluye:
- Nuevo campo `rejectionReason` en el modelo `SupplyOrderApprover`
- Endpoints para aprobar y rechazar solicitudes
- Validaciones de negocio correspondientes

## Orden de Implementación

### Fase 1: Migración de Base de Datos
**Prioridad: ALTA - Debe ejecutarse primero**

1. **Crear script de migración SQL**
   ```sql
   ALTER TABLE sp_supply_order_approver 
   ADD COLUMN rejection_reason VARCHAR(500) NULL;
   ```
   - Ejecutar en todos los ambientes (desarrollo, pruebas, producción)
   - Validar que la columna se haya agregado correctamente

### Fase 2: Actualización del Modelo de Dominio
**Prioridad: ALTA**

2. **Actualizar SupplyOrderApprover.java**
   - Archivo: `src/main/java/co/com/datacom/domain/models/supplyorder/SupplyOrderApprover.java`
   - Cambios:
     - Agregar campo `private final String rejectionReason;`
     - Actualizar el builder para incluir el nuevo campo

### Fase 3: Actualización de la Capa de Infraestructura - JPA
**Prioridad: ALTA**

3. **Actualizar SupplyOrderApproverData.java**
   - Archivo: `src/main/java/co/com/datacom/infrastructure/drivenAdapter/jpa/supplyorder/data/SupplyOrderApproverData.java`
   - Cambios:
     - Agregar campo `private String rejectionReason;`
     - Incluir anotación `@Column(name = "rejection_reason", length = 500)`

4. **Actualizar SupplyOrderApproverDataMapper.java**
   - Archivo: `src/main/java/co/com/datacom/infrastructure/drivenAdapter/jpa/supplyorder/mappers/SupplyOrderApproverDataMapper.java`
   - Cambios:
     - Método `toData()`: Agregar `.rejectionReason(supplyOrderApprover.getRejectionReason())`
     - Método `toEntity()`: Agregar `.rejectionReason(supplyOrderApproverData.getRejectionReason())`

### Fase 4: Actualización de la Capa de Entrada - Web
**Prioridad: ALTA**

5. **Actualizar SupplyOrderApproverDTO.java**
   - Archivo: `src/main/java/co/com/datacom/infrastructure/entryPoint/web/supplyorder/dto/SupplyOrderApproverDTO.java`
   - Cambios:
     - Agregar campo `private String rejectionReason;`

6. **Actualizar SupplyOrderApproverDTOMapper.java**
   - Archivo: `src/main/java/co/com/datacom/infrastructure/entryPoint/web/supplyorder/mapper/SupplyOrderApproverDTOMapper.java`
   - Cambios:
     - Método `toEntity()`: Agregar `.rejectionReason(dto.getRejectionReason())`
     - Método `toDTO()`: Agregar `.rejectionReason(approver.getRejectionReason())`

### Fase 5: Creación de Nuevos DTOs para Requests
**Prioridad: MEDIA**

7. **Crear SupplyOrderRejectionRequest.java**
   - Archivo: `src/main/java/co/com/datacom/infrastructure/entryPoint/web/supplyorder/dto/SupplyOrderRejectionRequest.java`
   - Contenido:
     ```java
     @Data
     @Builder(toBuilder = true)
     @AllArgsConstructor
     @NoArgsConstructor
     public class SupplyOrderRejectionRequest {
         @NotBlank(message = "El ID del aprobador es requerido")
         private String approverId;
         
         @NotBlank(message = "El motivo del rechazo es requerido")
         @Size(max = 500, message = "El motivo del rechazo no puede exceder 500 caracteres")
         private String rejectionReason;
     }
     ```

8. **Crear SupplyOrderApprovalRequest.java**
   - Archivo: `src/main/java/co/com/datacom/infrastructure/entryPoint/web/supplyorder/dto/SupplyOrderApprovalRequest.java`
   - Contenido:
     ```java
     @Data
     @Builder(toBuilder = true)
     @AllArgsConstructor
     @NoArgsConstructor
     public class SupplyOrderApprovalRequest {
         @NotBlank(message = "El ID del aprobador es requerido")
         private String approverId;
     }
     ```

### Fase 6: Actualización del Repositorio
**Prioridad: ALTA**

9. **Actualizar SupplyOrderRepository.java (Interface)**
   - Archivo: `src/main/java/co/com/datacom/domain/models/supplyorder/gateway/SupplyOrderRepository.java`
   - Cambios:
     - Agregar método: `void updateSupplyOrderApprover(String orderId, String approverId, boolean approved, Date approvalDate, String rejectionReason);`

10. **Actualizar SupplyOrderDataRepositoryAdapter.java**
    - Archivo: `src/main/java/co/com/datacom/infrastructure/drivenAdapter/jpa/supplyorder/adapters/SupplyOrderDataRepositoryAdapter.java`
    - Cambios:
      - Implementar método `updateSupplyOrderApprover()`
      - Incluir lógica para buscar la orden por ID
      - Incluir lógica para buscar el aprobador específico
      - Actualizar los campos del aprobador
      - Guardar los cambios

### Fase 7: Creación de Use Cases
**Prioridad: MEDIA**

11. **Crear ApproveSupplyOrderUseCase.java**
    - Archivo: `src/main/java/co/com/datacom/domain/usecase/supplyorder/ApproveSupplyOrderUseCase.java`
    - Funcionalidad:
      - Validar parámetros de entrada
      - Llamar al repositorio para actualizar el aprobador
      - Manejar logs y excepciones

12. **Crear RejectSupplyOrderUseCase.java**
    - Archivo: `src/main/java/co/com/datacom/domain/usecase/supplyorder/RejectSupplyOrderUseCase.java`
    - Funcionalidad:
      - Validar parámetros de entrada
      - Validar que el motivo de rechazo no esté vacío
      - Llamar al repositorio para actualizar el aprobador
      - Manejar logs y excepciones

### Fase 8: Actualización del Controlador
**Prioridad: MEDIA**

13. **Actualizar SupplyOrderController.java**
    - Archivo: `src/main/java/co/com/datacom/infrastructure/entryPoint/web/supplyorder/SupplyOrderController.java`
    - Cambios:
      - Agregar dependencias a los nuevos use cases
      - Agregar endpoint `@PostMapping("/approve/{orderId}")`
      - Agregar endpoint `@PostMapping("/reject/{orderId}")`
      - Incluir manejo de errores y validaciones

### Fase 9: Configuración de Beans
**Prioridad: BAJA**

14. **Actualizar UseCaseConfig.java**
    - Archivo: `src/main/java/co/com/datacom/config/UseCaseConfig.java`
    - Cambios:
      - Agregar bean para `ApproveSupplyOrderUseCase`
      - Agregar bean para `RejectSupplyOrderUseCase`

### Fase 10: Pruebas y Validaciones
**Prioridad: MEDIA**

15. **Crear pruebas unitarias**
    - Crear tests para los nuevos use cases
    - Crear tests para los mappers actualizados
    - Crear tests para el repositorio actualizado

16. **Crear pruebas de integración**
    - Probar los endpoints de aprobación y rechazo
    - Validar que los datos se guarden correctamente en la base de datos
    - Probar casos de error y validaciones

## Consideraciones Importantes

### Reglas de Negocio
1. **Campo rejectionReason**:
   - Solo debe tener valor cuando `approved = false`
   - Es obligatorio cuando se rechaza una solicitud
   - Máximo 500 caracteres
   - No debe tener valor cuando se aprueba una solicitud

2. **Validaciones**:
   - El `orderId` debe existir en la base de datos
   - El `approverId` debe existir dentro de la orden especificada
   - El aprobador no debe haber tomado una decisión previa
   - El motivo de rechazo es obligatorio para rechazos

### Compatibilidad hacia Atrás
- Todos los cambios deben mantener compatibilidad con el código existente
- Los campos existentes no deben modificarse
- Las respuestas JSON deben incluir el nuevo campo `rejectionReason`

### Manejo de Errores
- Validar que la orden exista antes de intentar actualizarla
- Validar que el aprobador exista en la orden específica
- Manejar excepciones de base de datos apropiadamente
- Proporcionar mensajes de error claros y útiles

## Endpoints API Resultantes

### Aprobar Solicitud
```
POST /api/supply-order/approve/{orderId}
Content-Type: application/json

{
    "approverId": "approver-123"
}
```

### Rechazar Solicitud
```
POST /api/supply-order/reject/{orderId}
Content-Type: application/json

{
    "approverId": "approver-123",
    "rejectionReason": "No cumple con el presupuesto establecido"
}
```

## Criterios de Aceptación

### Funcionales
- ✅ Un aprobador puede aprobar una solicitud proporcionando su ID
- ✅ Un aprobador puede rechazar una solicitud proporcionando su ID y el motivo
- ✅ El motivo del rechazo se guarda en la base de datos
- ✅ El motivo del rechazo es visible en las respuestas de la API
- ✅ Las validaciones impiden datos inválidos

### Técnicos
- ✅ Mantener arquitectura hexagonal existente
- ✅ Seguir patrones de diseño establecidos
- ✅ Incluir logs apropiados para auditoría
- ✅ Mantener compatibilidad hacia atrás
- ✅ Código limpio y bien documentado

## Tiempo Estimado
- **Fase 1**: 0.5 días
- **Fases 2-4**: 2 días
- **Fases 5-6**: 1.5 días
- **Fases 7-8**: 2 días
- **Fases 9-10**: 1 día

**Total estimado**: 7 días hábiles

## Riesgos y Mitigaciones

1. **Migración de Base de Datos**
   - Riesgo: Pérdida de datos o downtime
   - Mitigación: Probar en ambiente de desarrollo primero, hacer backup antes de la migración

2. **Compatibilidad hacia Atrás**
   - Riesgo: Romper funcionalidad existente
   - Mitigación: Pruebas exhaustivas de regresión

3. **Validaciones de Negocio**
   - Riesgo: Lógica inconsistente
   - Mitigación: Definir claramente las reglas de negocio y validar con stakeholders

## Entregables

1. Código fuente actualizado con todos los cambios
2. Scripts de migración de base de datos
3. Documentación de API actualizada
4. Pruebas unitarias e integración
5. Guía de despliegue

---

**Fecha de Creación**: $(date)
**Última Actualización**: $(date)
**Responsable**: Equipo de Desarrollo
**Estado**: Pendiente de Implementación 