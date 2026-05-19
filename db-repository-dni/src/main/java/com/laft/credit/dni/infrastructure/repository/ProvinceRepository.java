package com.laft.credit.dni.infrastructure.repository;

import com.laft.credit.dni.domain.Province;
import io.quarkus.hibernate.orm.PersistenceUnit;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class ProvinceRepository {

    @Inject
    EntityManager em;

    public Province findByCode(String code) {
        return em.find(Province.class, code);
    }

    public void persist(Province province) {
        em.persist(province);
    }

    public long count() {
        return em.createQuery("select count(p) from Province p", Long.class).getSingleResult();
    }
}
