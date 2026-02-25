
package com.uaid.domain;

import com.uaid.repository.AuthorityRepository;
import com.uaid.repository.ProfilRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class AuthorityInitializer implements CommandLineRunner {

    private static final Logger LOG = LoggerFactory.getLogger(AuthorityInitializer.class);

    private final AuthorityRepository authorityRepository;
    private final ProfilRepository profilRepository;

    public AuthorityInitializer(AuthorityRepository authorityRepository,
                                ProfilRepository profilRepository) {
        this.authorityRepository = authorityRepository;
        this.profilRepository = profilRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        creerAuthorities();
        creerProfils();
    }

    private void creerAuthorities() {
        List<String> requiredAuthorities = Arrays.asList(
            "ROLE_GESTIONAIRE",
            "ROLE_EDITEUR",
            "ROLE_CONSULTATION",
            "ROLE_ANALYSTE",
            "ROLE_AGENT"
        );

        for (String authorityName : requiredAuthorities) {
            if (authorityRepository.findById(authorityName).isEmpty()) {
                Authority authority = new Authority();
                authority.setName(authorityName);
                authorityRepository.save(authority);
                LOG.info("✅ Created authority: {}", authorityName);
            }
        }
    }

    private void creerProfils() {
        creerOuMettreAJourProfil(
            "chef_agence",
            Arrays.asList("ROLE_USER", "ROLE_GESTIONAIRE", "ROLE_EDITEUR", "ROLE_CONSULTANT")
        );

        creerOuMettreAJourProfil(
            "analyste",
            Arrays.asList("ROLE_USER", "ROLE_CONSULTANT", "ROLE_ANALYSTE")
        );

        creerOuMettreAJourProfil(
            "support",
            Arrays.asList("ROLE_USER", "ROLE_AGENT")
        );

    }

    private void creerOuMettreAJourProfil(String profileName, List<String> authorityNames) {
        Optional<Profil> existingProfil = profilRepository.findByNomProfil(profileName);
        Profil profil;

        if (existingProfil.isPresent()) {
            profil = existingProfil.get();
            profil.getAuthorities().clear();
            LOG.info("🔄 Updating existing profile: {}", profileName);
        } else {
            profil = new Profil(profileName);
            LOG.info("✅ Creating new profile: {}", profileName);
        }

        for (String authorityName : authorityNames) {
            Optional<Authority> authority = authorityRepository.findById(authorityName);
            if (authority.isPresent()) {
                profil.addAuthority(authority.get());
                LOG.info("   ➕ Added authority {} to profile {}", authorityName, profileName);
            } else {
                LOG.warn("⚠️ Authority {} not found for profile {}", authorityName, profileName);
            }
        }

        profilRepository.save(profil);
        LOG.info("💾 Saved profile: {}", profileName);
    }
}

