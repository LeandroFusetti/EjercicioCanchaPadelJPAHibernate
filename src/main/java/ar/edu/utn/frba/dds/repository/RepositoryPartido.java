package ar.edu.utn.frba.dds.repository;

import ar.edu.utn.frba.dds.entities.Jugador;
import ar.edu.utn.frba.dds.entities.Partido;
import io.github.flbulgarelli.jpa.extras.simple.WithSimplePersistenceUnit;

import java.util.List;

public class RepositoryPartido implements WithSimplePersistenceUnit {
  public RepositoryPartido() {

  }
  public void registrar(Partido partido) {

    entityManager().persist(partido);

  }
  public List<Partido> todos() {
    return entityManager()
        .createQuery("from Partido ")

        .getResultList();
  }
  public Partido buscar(long id) {

    return entityManager().find(Partido.class, id);
  }

}
