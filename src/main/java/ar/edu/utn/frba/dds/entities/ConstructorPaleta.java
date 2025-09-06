package ar.edu.utn.frba.dds.entities;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class ConstructorPaleta {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String nombre;
  private String domicilio;



  public ConstructorPaleta(String nombre, String domicilio) {
    this.nombre = nombre;
    this.domicilio = domicilio;
  }
  public ConstructorPaleta() {}
}
