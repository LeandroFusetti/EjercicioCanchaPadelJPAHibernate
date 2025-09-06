package ar.edu.utn.frba.dds;

import ar.edu.utn.frba.dds.entities.Cancha;
import ar.edu.utn.frba.dds.entities.Color;
import ar.edu.utn.frba.dds.entities.ConstructorPaleta;
import ar.edu.utn.frba.dds.entities.Jugador;
import ar.edu.utn.frba.dds.entities.Paleta;
import ar.edu.utn.frba.dds.entities.Partido;
import ar.edu.utn.frba.dds.repository.RepositoryJugadores;
import ar.edu.utn.frba.dds.repository.RepositoryPartido;
import io.github.flbulgarelli.jpa.extras.test.SimplePersistenceTest;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JugadoresTest implements SimplePersistenceTest {
  private final RepositoryJugadores repositoryJugadores = new RepositoryJugadores();
  private final RepositoryPartido repositoryPartido = new RepositoryPartido();
  @Test
  void crearJugadoryPersistirlo() {
    ConstructorPaleta constructorPaleta=  new ConstructorPaleta("mi constructor", "mi domicilio");
    Paleta paleta = new Paleta("mi paleta",50,new Color("rojo"),constructorPaleta);
    Jugador jugador = new Jugador("Juan","Perez","Calle 123",
        LocalDate.of(1992, 11, 15),
        paleta);

    repositoryJugadores.registrar(jugador);

    repositoryJugadores.getTransaction().commit();
    assertEquals(1, repositoryJugadores.todos().size());
    assertEquals(1, repositoryJugadores.todos().get(0).getId());

  }

  @Test
  void buscarJugador() {

    //assertEquals(1, repositoryJugadores.buscar(1).getId());
    assertEquals(1, repositoryJugadores.todos().size());

  }
  @Test
  void persistirPartido(){
    ConstructorPaleta constructorPaleta=  new ConstructorPaleta("mi constructor", "mi domicilio");
    Cancha cancha = new Cancha("mi cancha",true,new Color("azul"));
    Jugador jugador = new Jugador("Juan","Perez","Calle 123",
        LocalDate.of(1992, 11, 15),
        new Paleta("mi paleta",50,new Color("rojo"),constructorPaleta));

    Partido partido = new Partido(LocalDate.of(2021, 11, 15),
        LocalDate.of(2021, 11, 25),new Color("rojo"),cancha);



    repositoryJugadores.registrar(jugador);

    partido.setJugador(jugador);
    repositoryPartido.registrar(partido);
    entityManager().getTransaction().commit();
    //assertEquals(1,repositoryPartido.todos().get(0).getId());
    assertEquals(1, repositoryJugadores.todos().size());

  }


}
