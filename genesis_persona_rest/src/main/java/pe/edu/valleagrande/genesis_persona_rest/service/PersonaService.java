package pe.edu.valleagrande.genesis_persona_rest.service;

import pe.edu.valleagrande.genesis_persona_rest.model.Persona;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PersonaService {
    Flux<Persona> findAll();
    Mono<Persona> findById(Long id);
    Mono<Persona> save(Persona p);
    Mono<Persona> update(Long id, Persona p);
    Mono<Void> deleteById(Long id);
}
