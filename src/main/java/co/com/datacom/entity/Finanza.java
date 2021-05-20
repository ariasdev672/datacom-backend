package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "indicadores_de_gestion")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Finanza extends Transversal implements Serializable {
}
