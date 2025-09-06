package ar.edu.utn.frba.dds.entities;

import javax.persistence.AttributeOverride;
import javax.persistence.AttributeOverrides;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;

@Entity
public class Paleta {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String nombre;
  private Integer grosor;

  @ManyToOne(cascade = CascadeType.PERSIST)
  private ConstructorPaleta constructor;

  @Embedded
  @AttributeOverride(
      name = "descripcion",
      column = @Column(name = "color_paleta")
  )
  private Color color;

  public Paleta(String nombre, Integer grosor, Color color, ConstructorPaleta constructor){
    this.nombre = nombre;
    this.grosor = grosor;
    this.color = color;
    this.constructor = constructor;
  }

  public Paleta() {

  }
}
