package ar.edu.utn.frba.dds.repository;

import ar.edu.utn.frba.dds.entities.Jugador;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;


import java.util.List;

public class RepositoryJugadores implements WithSimplePersistenceUnit {

  public RepositoryJugadores() {

  }

  public void registrar(Jugador jugador) {

    entityManager().persist(jugador);

  }
  public List<Jugador> todos() {
    return entityManager()
        .createQuery("from Jugador")

        .getResultList();
  }
  public Jugador buscar(long id) {

    return entityManager().find(Jugador.class, id);
  }
}
