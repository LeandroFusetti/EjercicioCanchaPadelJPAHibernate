package ar.edu.utn.frba.dds.entities;

import javax.persistence.AttributeOverride;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import java.time.LocalDate;

@Entity
public class Partido {


  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private LocalDate fechaInicio;
  private LocalDate fechaFin;


  @Embedded
  @AttributeOverride(
      name = "descripcion",
      column = @Column(name = "color_cancha")
  )
  private Color colorCancha;

  @ManyToOne
  @JoinColumn(name = "jugador_id")
  private Jugador jugador;

  @ManyToOne(cascade = CascadeType.PERSIST)
  private Cancha canchaAsociada;

  public Partido(LocalDate fechaInicio, LocalDate fechaFin,Color colorCancha,Cancha cancha) {
    this.fechaInicio = fechaInicio;
    this.fechaFin = fechaFin;
    this.colorCancha = colorCancha;
    this.canchaAsociada = cancha;
  }
  public void setJugador(Jugador jugador) {
    this.jugador = jugador;
  }

  public Long getId() {
    return id;
  }

  public LocalDate getFechaInicio() {
    return fechaInicio;
  }

  public LocalDate getFechaFin() {
    return fechaFin;
  }

  public Jugador getJugador() {
    return jugador;
  }
  public Partido() {
  }
}
