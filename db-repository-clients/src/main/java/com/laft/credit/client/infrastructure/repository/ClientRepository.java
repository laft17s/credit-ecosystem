package com.laft.credit.client.infrastructure.repository;

import com.laft.credit.client.domain.Client;
import io.quarkus.hibernate.orm.PersistenceUnit;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class ClientRepository {

    @Inject
    EntityManager em;

    public Client findById(String id) {
        return em.find(Client.class, id);
    }

    public void persist(Client client) {
        em.persist(client);
    }

    public long count() {
        return em.createQuery("select count(c) from Client c", Long.class).getSingleResult();
    }
}
