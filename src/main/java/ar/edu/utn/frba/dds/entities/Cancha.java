package ar.edu.utn.frba.dds.entities;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Cancha {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
 private String nombre;
 private Boolean tieneIluminacion;

  @Embedded
  @AttributeOverride(
      name = "descripcion",
      column = @Column(name = "color_cancha")
  )
 private Color color;


 public Cancha(String nombre, Boolean tieneIluminacion,Color color) {
   this.nombre = nombre;
   this.tieneIluminacion = tieneIluminacion;
   this.color = color;
 }


 public Cancha() {
 }
}
