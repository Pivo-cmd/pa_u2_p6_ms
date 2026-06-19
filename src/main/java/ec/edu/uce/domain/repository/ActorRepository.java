package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Actor;

public interface ActorRepository {
    public void agregarActor(Actor actor);
    public Actor buscarActor(Integer id);
}
