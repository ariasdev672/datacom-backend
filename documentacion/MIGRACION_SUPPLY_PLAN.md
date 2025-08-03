# 📋 Documentación de Migración: SupplyOrderProject → SupplyOrderPlanItem

## 🎯 Objetivo

Este documento describe el proceso de migración de datos desde la estructura antigua `SupplyOrderProject` hacia la nueva estructura `SupplyOrderPlanItem` como parte de la implementación del módulo SupplyPlan.

## 📊 Cambios Arquitectónicos

### **Estructura Anterior:**
```
SupplyOrder → List<SupplyOrderProject>
SupplyOrderProject → Project (referencia)
```

### **Estructura Nueva:**
```
SupplyOrder → List<SupplyOrderPlanItem>
SupplyOrderPlanItem → SupplyPlanItem (referencia)
SupplyPlanItem → SupplyPlan (referencia)
```

## 🚀 Proceso de Migración

### **Fase 1: Preparación**
1. **Backup de datos existentes**
   ```sql
   CREATE TABLE supply_order_project_backup AS 
   SELECT * FROM supply_order_project;
   ```

2. **Verificar integridad de datos**
   ```sql
   SELECT COUNT(*) FROM supply_order_project;
   SELECT COUNT(*) FROM project;
   SELECT COUNT(*) FROM supply_order;
   ```

### **Fase 2: Ejecución de Migración**
1. **Ejecutar script principal de migración**
   ```bash
   # El script V4__migrate_supply_order_project_to_plan_item.sql se ejecuta automáticamente
   # al iniciar la aplicación con Flyway
   ```

2. **Verificar resultados de migración**
   ```sql
   -- Verificar planes creados
   SELECT COUNT(*) FROM supply_plan WHERE id LIKE 'SP-TEMP-%';
   
   -- Verificar items creados
   SELECT COUNT(*) FROM supply_plan_item WHERE plan_id LIKE 'SP-TEMP-%';
   
   -- Verificar relaciones migradas
   SELECT COUNT(*) FROM supply_order_plan_item WHERE id LIKE 'PLAN-ITEM-%';
   ```

### **Fase 3: Validación**
1. **Verificar integridad de datos migrados**
   ```sql
   -- Comparar totales
   SELECT 
       (SELECT COUNT(*) FROM supply_order_project) as original_count,
       (SELECT COUNT(*) FROM supply_order_plan_item WHERE id LIKE 'PLAN-ITEM-%') as migrated_count;
   
   -- Verificar presupuestos
   SELECT 
       plan_id,
       SUM(total_budget) as total_budget,
       SUM(used_budget) as used_budget
   FROM supply_plan_item 
   WHERE plan_id LIKE 'SP-TEMP-%'
   GROUP BY plan_id;
   ```

2. **Verificar relaciones**
   ```sql
   -- Verificar que todas las órdenes tienen sus relaciones
   SELECT 
       so.id as supply_order_id,
       COUNT(sopi.id) as plan_items_count
   FROM supply_order so
   LEFT JOIN supply_order_plan_item sopi ON so.id = sopi.supply_order_id
   WHERE sopi.id LIKE 'PLAN-ITEM-%'
   GROUP BY so.id;
   ```

### **Fase 4: Limpieza (Opcional)**
1. **Ejecutar script de limpieza**
   ```bash
   # Solo después de verificar que la migración fue exitosa
   # El script V6__cleanup_old_supply_order_project.sql
   ```

## 📁 Scripts de Migración

### **Scripts Principales:**
- `V4__migrate_supply_order_project_to_plan_item.sql` - Migración principal
- `V4_1__rollback_supply_order_project_migration.sql` - Rollback
- `V5__insert_test_data_supply_plan.sql` - Datos de prueba
- `V6__cleanup_old_supply_order_project.sql` - Limpieza

### **Orden de Ejecución:**
1. V4 (Migración principal)
2. V5 (Datos de prueba)
3. V6 (Limpieza - solo después de validación)

## 🔄 Rollback

### **En caso de problemas:**
1. **Ejecutar script de rollback**
   ```bash
   # El script V4_1__rollback_supply_order_project_migration.sql
   # elimina solo los datos creados durante la migración
   ```

2. **Verificar rollback**
   ```sql
   SELECT COUNT(*) FROM supply_order_plan_item WHERE id LIKE 'PLAN-ITEM-%';
   SELECT COUNT(*) FROM supply_plan WHERE id LIKE 'SP-TEMP-%';
   ```

## ⚠️ Consideraciones Importantes

### **Antes de la Migración:**
- ✅ Hacer backup completo de la base de datos
- ✅ Ejecutar en ambiente de desarrollo/pruebas primero
- ✅ Verificar que no hay transacciones activas
- ✅ Tener plan de rollback preparado

### **Durante la Migración:**
- ⏸️ Detener aplicaciones que usen las tablas
- 📊 Monitorear logs de Flyway
- 🔍 Verificar cada paso de la migración

### **Después de la Migración:**
- ✅ Validar integridad de datos
- ✅ Probar funcionalidad de la aplicación
- ✅ Verificar que los presupuestos son correctos
- ✅ Confirmar que las relaciones están intactas

## 📈 Métricas de Migración

### **Datos Esperados:**
- **Planes temporales creados:** 1 por cada proyecto único
- **Items de plan creados:** 1 por cada proyecto único
- **Relaciones migradas:** 1 por cada SupplyOrderProject

### **Validaciones Post-Migración:**
```sql
-- Verificar totales
SELECT 
    'Planes creados' as metric,
    COUNT(*) as count
FROM supply_plan 
WHERE id LIKE 'SP-TEMP-%'
UNION ALL
SELECT 
    'Items creados' as metric,
    COUNT(*) as count
FROM supply_plan_item 
WHERE plan_id LIKE 'SP-TEMP-%'
UNION ALL
SELECT 
    'Relaciones migradas' as metric,
    COUNT(*) as count
FROM supply_order_plan_item 
WHERE id LIKE 'PLAN-ITEM-%';
```

## 🎯 Próximos Pasos

### **Después de la Migración Exitosa:**
1. **Actualizar aplicaciones cliente** para usar la nueva API
2. **Configurar planes de abastecimiento reales** reemplazando los temporales
3. **Entrenar usuarios** en el nuevo sistema
4. **Monitorear** el funcionamiento del nuevo módulo

### **Mantenimiento:**
- Revisar logs de aplicación regularmente
- Monitorear performance de consultas
- Actualizar documentación según sea necesario

---

## 📞 Contacto

Para preguntas o problemas durante la migración:
- **Equipo de Desarrollo:** [Contacto del equipo]
- **DBA:** [Contacto DBA]
- **Documentación:** [Enlace a documentación completa] 