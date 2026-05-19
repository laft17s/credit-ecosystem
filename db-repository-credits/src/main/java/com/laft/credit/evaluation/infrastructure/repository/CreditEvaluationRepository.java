package com.laft.credit.evaluation.infrastructure.repository;

import com.laft.credit.evaluation.domain.CreditEvaluation;
import io.quarkus.hibernate.orm.PersistenceUnit;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class CreditEvaluationRepository {

    @Inject
    @PersistenceUnit("credits")
    EntityManager em;

    public void persist(CreditEvaluation eval) {
        em.persist(eval);
    }
}
