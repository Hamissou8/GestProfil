package com.uaid.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link com.uaid.domain.Profil} entity. This class is used
 * in {@link com.uaid.web.rest.ProfilResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /profils?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProfilCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter nomProfil;

    private Boolean distinct;

    public ProfilCriteria() {}

    public ProfilCriteria(ProfilCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.nomProfil = other.optionalNomProfil().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProfilCriteria copy() {
        return new ProfilCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getNomProfil() {
        return nomProfil;
    }

    public Optional<StringFilter> optionalNomProfil() {
        return Optional.ofNullable(nomProfil);
    }

    public StringFilter nomProfil() {
        if (nomProfil == null) {
            setNomProfil(new StringFilter());
        }
        return nomProfil;
    }

    public void setNomProfil(StringFilter nomProfil) {
        this.nomProfil = nomProfil;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ProfilCriteria that = (ProfilCriteria) o;
        return Objects.equals(id, that.id) && Objects.equals(nomProfil, that.nomProfil) && Objects.equals(distinct, that.distinct);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nomProfil, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProfilCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalNomProfil().map(f -> "nomProfil=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
