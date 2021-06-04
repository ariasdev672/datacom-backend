package co.com.datacom.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "personal_institucion_educativa")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PersonalInstitucionEducativa extends DatosPersonales {

    @ManyToOne
    @JoinColumn(name = "id_institucion_educativa")
    private InstitucionesEducativas intitucionesEducativas;
}
