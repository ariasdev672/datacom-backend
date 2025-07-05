package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "infraestructura_salud")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InfraestructuraSalud extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
    @OneToOne
    @JoinColumn(name = "tipo_infraestructura_salud_id", referencedColumnName = "id", nullable = false)
    private Parametro tipoInfraestructura;
    
    @Column(name = "area_construida", length=50)
    private String areaConstruida;
    
    @Column(name = "area_total", length=50)
    private String areaTotal;
    
    @Column(name = "telefono", length=15)
    private String telefono;
    
    @Column(name = "celular", length=15)
    private String celular;
    
    @Column(name = "radio_telefono", length=15)
    private String radioTelefono;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "encuesta_id")
    private Encuesta encuesta;
    
    @OneToMany(mappedBy = "infraestructuraSalud")
    private List<ServicioInfraestructuraSalud> servicioInfraestructuraSalud;

}
