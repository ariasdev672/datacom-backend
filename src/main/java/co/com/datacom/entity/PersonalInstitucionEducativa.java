package co.com.datacom.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "personal_institucion_educativa")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class PersonalInstitucionEducativa extends DatosPersonales {

	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "id_institucion_educativa")
    private InstitucionesEducativas intitucionesEducativas;
    
    @OneToOne
    @JoinColumn(name = "cargo_id", referencedColumnName = "id", nullable = false)
    private Parametro cargo;
}
