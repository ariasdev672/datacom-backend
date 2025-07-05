package co.com.datacom.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "ico_area")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class IcoArea extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Column(name = "descripcion", length=150)
    private String descripcion;
	
	@Column(name = "porcentaje", length=150)
    private Double porcentaje;

}
