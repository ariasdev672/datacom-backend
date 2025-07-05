package co.com.datacom.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "tipo_encuestas")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@ToString
public class TipoEncuesta extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Column(name = "icono" , nullable = true, length = 35)
    private String icono;
	
	@Column(name = "color_icono" , nullable = true, length = 35)
    private String colorIcono;
	
	@Column(name = "title" , nullable = false, length = 45)
    private String title;
	
	@Column(name = "sub_title" , nullable = true, length = 45)
    private String subTitle;
	
	@Column(name = "link" , nullable = false, length = 45)
    private String link;

}
