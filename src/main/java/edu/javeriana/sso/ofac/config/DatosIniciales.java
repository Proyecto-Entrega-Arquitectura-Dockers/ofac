package edu.javeriana.sso.ofac.config;

import edu.javeriana.sso.ofac.model.CedulaRestringida;
import edu.javeriana.sso.ofac.repo.RepoListaCedulas;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatosIniciales {

    @Bean
    CommandLineRunner cargarListaRestrictiva(RepoListaCedulas repo) {
        return args -> {
            if (!repo.existsById("1000000001")) {
                repo.save(new CedulaRestringida("1000000001", "Lista de prueba"));
            }
            if (!repo.existsById("1000000002")) {
                repo.save(new CedulaRestringida("1000000002", "Lista de prueba"));
            }
        };
    }
}
