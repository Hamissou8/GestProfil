package com.uaid.service;

import com.uaid.domain.*; // for static metamodels
import com.uaid.domain.Profil;
import com.uaid.repository.ProfilRepository;
import com.uaid.service.criteria.ProfilCriteria;
import com.uaid.service.dto.ProfilDTO;
import com.uaid.service.mapper.ProfilMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link Profil} entities in the database.
 * The main input is a {@link ProfilCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link ProfilDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class ProfilQueryService extends QueryService<Profil> {

    private static final Logger LOG = LoggerFactory.getLogger(ProfilQueryService.class);

    private final ProfilRepository profilRepository;

    private final ProfilMapper profilMapper;

    public ProfilQueryService(ProfilRepository profilRepository, ProfilMapper profilMapper) {
        this.profilRepository = profilRepository;
        this.profilMapper = profilMapper;
    }

    /**
     * Return a {@link Page} of {@link ProfilDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<ProfilDTO> findByCriteria(ProfilCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<Profil> specification = createSpecification(criteria);
        return profilRepository.findAll(specification, page).map(profilMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(ProfilCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<Profil> specification = createSpecification(criteria);
        return profilRepository.count(specification);
    }

    /**
     * Function to convert {@link ProfilCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<Profil> createSpecification(ProfilCriteria criteria) {
        Specification<Profil> specification = Specification.where(null);
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = Specification.allOf(
                Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : null,
                buildRangeSpecification(criteria.getId(), Profil_.id),
                buildStringSpecification(criteria.getNomProfil(), Profil_.nomProfil)
            );
        }
        return specification;
    }
}
