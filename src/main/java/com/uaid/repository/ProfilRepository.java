package com.uaid.repository;

import com.uaid.domain.Profil;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA repository for the Profil entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ProfilRepository extends JpaRepository<Profil, Long>, JpaSpecificationExecutor<Profil> {
    Optional<Profil> findByNomProfil(String nomProfil);
    boolean existsByNomProfil(String nomProfil);
}
