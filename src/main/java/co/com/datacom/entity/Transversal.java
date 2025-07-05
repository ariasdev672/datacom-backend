package co.com.datacom.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@MappedSuperclass
public class Transversal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "estado")
    private Boolean estado;

    //@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "fecha_creacion")
    private String fechaCreacion;
    
    //@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "usuario_creacion")
    private String usuarioCreacion;

    //@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "fecha_actualizacion")
    private String fechaActualizacion;
    
    //@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "usuario_actualizacion")
    private String usuarioActualizacion;
    
    @PrePersist
    public void prePersist() {

    	this.fechaCreacion =LocalDate.now().toString() ;
    //	this.usuarioCreacion = "enarvaezo";
        this.fechaActualizacion = LocalDate.now().toString();
    	this.estado = true;
    }
    
    @PreUpdate
    public void preUpdate() {
    	this.fechaActualizacion = LocalDate.now().toString();
    //	this.usuarioActualizacion = "enarvaezo";
    }



}
