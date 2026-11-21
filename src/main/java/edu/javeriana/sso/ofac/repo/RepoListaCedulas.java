package edu.javeriana.sso.ofac.repo;

import edu.javeriana.sso.ofac.model.CedulaRestringida;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepoListaCedulas extends JpaRepository<CedulaRestringida, String> {
}
