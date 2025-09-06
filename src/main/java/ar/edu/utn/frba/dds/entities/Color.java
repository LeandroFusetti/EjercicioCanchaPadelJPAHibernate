package ar.edu.utn.frba.dds.entities;


import javax.persistence.Embeddable;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Embeddable
public class Color {



  private String descripcion;


public Color() {

}
public Color(String descripcion) {
  this.descripcion = descripcion;
}

}
