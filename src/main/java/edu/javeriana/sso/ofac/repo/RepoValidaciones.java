package edu.javeriana.sso.ofac.repo;

import edu.javeriana.sso.ofac.model.Validacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepoValidaciones extends JpaRepository<Validacion, String> {
}
