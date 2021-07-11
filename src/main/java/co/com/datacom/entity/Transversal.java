package co.com.datacom.entity;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;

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

    @Column(name = "estado")
    private Boolean estado;

    @Column(name = "fecha_creacion")
    private String fechaCreacion;

    @Column(name = "usuario_creacion")
    private String usuarioCreacion;

    @Column(name = "fecha_actualizacion")
    private String fechaActualizacion;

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
