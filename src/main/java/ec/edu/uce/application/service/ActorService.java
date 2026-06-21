package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Actor;
import ec.edu.uce.domain.repository.ActorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ActorService {
    @Inject
    private ActorRepository actrepo;
    
    public void agregarActor(Actor actor) {
        this.actrepo.agregarActor(actor);
    }

    public void buscarYMostrarActor(Integer id) {
        Actor actor = this.actrepo.buscarActor(id);
        if (actor != null) {
            System.out.println(actor);
        } else {
            System.out.println("Actor no encontrado");
        }
    }
    public Actor buscarPorId(Integer id){
        return this.actrepo.buscarActor(id);
    }
}
