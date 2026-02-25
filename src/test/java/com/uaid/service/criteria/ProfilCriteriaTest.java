package com.uaid.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProfilCriteriaTest {

    @Test
    void newProfilCriteriaHasAllFiltersNullTest() {
        var profilCriteria = new ProfilCriteria();
        assertThat(profilCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void profilCriteriaFluentMethodsCreatesFiltersTest() {
        var profilCriteria = new ProfilCriteria();

        setAllFilters(profilCriteria);

        assertThat(profilCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void profilCriteriaCopyCreatesNullFilterTest() {
        var profilCriteria = new ProfilCriteria();
        var copy = profilCriteria.copy();

        assertThat(profilCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(profilCriteria)
        );
    }

    @Test
    void profilCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var profilCriteria = new ProfilCriteria();
        setAllFilters(profilCriteria);

        var copy = profilCriteria.copy();

        assertThat(profilCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(profilCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var profilCriteria = new ProfilCriteria();

        assertThat(profilCriteria).hasToString("ProfilCriteria{}");
    }

    private static void setAllFilters(ProfilCriteria profilCriteria) {
        profilCriteria.id();
        profilCriteria.nomProfil();
        profilCriteria.distinct();
    }

    private static Condition<ProfilCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) && condition.apply(criteria.getNomProfil()) && condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProfilCriteria> copyFiltersAre(ProfilCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getNomProfil(), copy.getNomProfil()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
