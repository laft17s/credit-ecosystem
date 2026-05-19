package com.laft.credit.infrastructure.persistence;

import com.laft.credit.dni.domain.Province;
import com.laft.credit.dni.infrastructure.repository.ProvinceRepository;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import io.quarkus.narayana.jta.QuarkusTransaction;

@ApplicationScoped
public class DataInitializer {

    @Inject
    ProvinceRepository provinceRepository;

    public void onStart(@Observes StartupEvent ev) {
        QuarkusTransaction.requiringNew().run(() -> {
            if (provinceRepository.count() == 0) {
                // Sierra
                provinceRepository.persist(new Province("01", "Azuay", "Sierra"));
                provinceRepository.persist(new Province("02", "Bolívar", "Sierra"));
                provinceRepository.persist(new Province("03", "Cañar", "Sierra"));
                provinceRepository.persist(new Province("04", "Carchi", "Sierra"));
                provinceRepository.persist(new Province("05", "Cotopaxi", "Sierra"));
                provinceRepository.persist(new Province("06", "Chimborazo", "Sierra"));
                provinceRepository.persist(new Province("10", "Imbabura", "Sierra"));
                provinceRepository.persist(new Province("11", "Loja", "Sierra"));
                provinceRepository.persist(new Province("17", "Pichincha", "Sierra"));
                provinceRepository.persist(new Province("18", "Tungurahua", "Sierra"));
                provinceRepository.persist(new Province("23", "Santo Domingo de los Tsáchilas", "Sierra"));

                // Costa
                provinceRepository.persist(new Province("07", "El Oro", "Costa"));
                provinceRepository.persist(new Province("08", "Esmeraldas", "Costa"));
                provinceRepository.persist(new Province("09", "Guayas", "Costa"));
                provinceRepository.persist(new Province("12", "Los Ríos", "Costa"));
                provinceRepository.persist(new Province("13", "Manabí", "Costa"));
                provinceRepository.persist(new Province("24", "Santa Elena", "Costa"));

                // Amazonía
                provinceRepository.persist(new Province("14", "Morona Santiago", "Amazonía"));
                provinceRepository.persist(new Province("15", "Napo", "Amazonía"));
                provinceRepository.persist(new Province("16", "Pastaza", "Amazonía"));
                provinceRepository.persist(new Province("19", "Zamora Chinchipe", "Amazonía"));
                provinceRepository.persist(new Province("21", "Sucumbíos", "Amazonía"));
                provinceRepository.persist(new Province("22", "Orellana", "Amazonía"));

                // Insular y Exterior
                provinceRepository.persist(new Province("20", "Galápagos", "Insular"));
                provinceRepository.persist(new Province("30", "Exterior", "Exterior"));
            }
        });
    }
}
