package com.laft.credit.risks.infrastructure.persistence;

import com.laft.credit.client.domain.Client;
import com.laft.credit.client.infrastructure.repository.ClientRepository;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import io.quarkus.narayana.jta.QuarkusTransaction;
import java.math.BigDecimal;

@ApplicationScoped
public class DataInitializer {

    @Inject
    ClientRepository clientRepository;

    public void onStart(@Observes StartupEvent ev) {
        QuarkusTransaction.requiringNew().run(() -> {
            if (clientRepository.count() == 0) {
                // Populate some test clients in db_clients
                clientRepository.persist(new Client("1721544896", new BigDecimal("2500")));
                clientRepository.persist(new Client("1234567890", new BigDecimal("1500")));
                clientRepository.persist(new Client("0987654321", new BigDecimal("3000")));
            }
        });
    }
}
