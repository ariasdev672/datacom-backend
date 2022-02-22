package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "tercero")
@SuperBuilder
@AllArgsConstructor
public class Tercero extends Transversal {

}
