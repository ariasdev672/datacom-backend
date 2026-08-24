package co.com.datacom.permisson;

import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * PASO 5a — La entidad de Hibernate.
 * -----------------------------------------------------------------
 * Esta clase SÍ conoce Hibernate (por eso tiene las anotaciones
 * @Entity, @Table, @Column). Es la representación de la tabla en la
 * base de datos. Nota que es una clase DISTINTA de `PermisoRuta`
 * (el modelo de dominio del paso 1): esa separación es intencional,
 * para que el dominio nunca dependa de Hibernate.
 *
 * Restricción única (idUsuario + nombreRuta): un usuario no puede
 * tener dos filas para la misma ruta, evita datos duplicados/inconsistentes.
 */


@Entity
@Table(name = "permiso_ruta", uniqueConstraints = @UniqueConstraint(columnNames = {"idUsuario", "ruta"}))
public class PermisoRutaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    

    @Column(name = "idUsuario", nullable = false)
    private UUID idUsuario;

    @Column(name = "ruta", nullable = false)
    private String ruta;


    @Column(name = "permiso", nullable = false)
    private boolean enabled;

    protected PermisoRutaEntity() {
    }
    
    public PermisoRutaEntity(UUID idUsuario, String ruta, boolean enabled) {
        this.idUsuario = idUsuario;
        this.ruta = ruta;
        this.enabled = enabled;
    }



    public UUID getId() {
        return id;
    }

    public UUID getIdUsuario() {
        return idUsuario;
    }

    public String getRuta() {
        return ruta;
    }
    
    public boolean isEnabled() {
        return enabled;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setIdUsuario(UUID idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public String toString() {
        return "PermisoRutaEntity [id=" + id + ", idUsuario=" + idUsuario + ", ruta=" + ruta + ", enabled=" + enabled + "]";
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, idUsuario, ruta, enabled);
    }
}
