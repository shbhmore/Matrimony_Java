package in.samthecoder.matrimonial.repository;

import in.samthecoder.matrimonial.model.preference.PartnerPreference;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PartnerPreferenceRepository extends JpaRepository<PartnerPreference, Long> {

    /**
     * Efficiently fetches preferences using the Person's ID.
     * Prevents unnecessary joins with the Person table.
     */
    @Query("SELECT p FROM PartnerPreference p WHERE p.person.personId = :personId")
    Optional<PartnerPreference> findByPersonId(@Param("personId") Long personId);

    /**
     * Checks if a user has already set their preferences.
     */
    boolean existsByPerson_PersonId(Long personId);
}
