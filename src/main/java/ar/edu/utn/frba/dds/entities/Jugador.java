package ar.edu.utn.frba.dds.entities;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Transient;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Entity
public class Jugador {



  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nombre;
  private String apellido;
  private String domicilio;
  private LocalDate fechaNacimiento;

  @ManyToOne(cascade = CascadeType.PERSIST)
  //@Transient
  private Paleta paleta;

  @ManyToMany
  private List<Partido> partidosJugados;

  public Jugador(String nombre, String apellido, String domicilio, LocalDate fechaNacimiento, Paleta paleta){
    this.nombre = nombre;
    this.apellido = apellido;
    this.domicilio = domicilio;
    this.fechaNacimiento = fechaNacimiento;
    this.paleta = paleta;
    this.partidosJugados= new ArrayList<>();
  }

  public LocalDate getFechaNacimiento() {
    return fechaNacimiento;
  }

  public String getDomicilio() {
    return domicilio;
  }

  public String getApellido() {
    return apellido;
  }

  public String getNombre() {
    return nombre;
  }

  public Long getId() {
    return id;
  }

  public Jugador(){

  }
}
