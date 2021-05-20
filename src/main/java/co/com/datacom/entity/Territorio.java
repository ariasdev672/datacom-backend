package co.com.datacom.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "territorio")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Territorio extends Transversal implements Serializable {

    @Column(name = "plan_de_ordenamiento")
    private Boolean planDeOrdenamiento;
    @Column(name = "plan_de_gestion_ambiental")
    private Boolean planDeGestionAmbiental;
    @Column(name = "delimitacion_de_areas_protegidas")
    private Boolean delimitacionDeAreasProtegidas;
    @Column(name = "plan_de_ordenamiento_de_cuentas_hidricas")
    private Boolean planDeOrdenamientoDeCuentasHidricas;
    @Column(name = "zona_forestales_protectoras")
    private Boolean zonasForestalesProtectoras;
    @Column(name = "en_zona_de_parque_naturales")
    private Boolean enZonaDeParquesNaturales;
    @Column(name = "catastro_actualizado")
    private Boolean catastroActualizado;
}
