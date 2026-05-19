package com.laft.credit.movement.infrastructure.repository;

import com.laft.credit.movement.domain.Movement;
import io.quarkus.hibernate.orm.PersistenceUnit;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import java.util.List;

@ApplicationScoped
public class MovementRepository {

    @Inject
    @PersistenceUnit("movements")
    EntityManager em;

    public void persist(Movement movement) {
        em.persist(movement);
    }

    public List<Movement> findByCedula(String cedula) {
        return em.createQuery("select m from Movement m where m.cedula = :cedula", Movement.class)
                .setParameter("cedula", cedula)
                .getResultList();
    }
}
