package in.samthecoder.matrimonial.repository;

import in.samthecoder.matrimonial.model.personal.Person;
import in.samthecoder.matrimonial.model.profession.ProfessionDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfessionDetailsRepository extends JpaRepository<ProfessionDetails, Long> {

    /**
     * Used by BiodataService to link professional details to a specific person.
     */
    Optional<ProfessionDetails> findByPerson(Person person);

    /**
     * Big Data Optimization: Fetches details by Person ID directly
     * to avoid loading the entire Person entity first.
     */
    @Query("SELECT pd FROM ProfessionDetails pd WHERE pd.person.personId = :personId")
    Optional<ProfessionDetails> findByPersonId(@Param("personId") Long personId);

    /**
     * Efficiently checks if a profile has listed income for completion score logic.
     */
    boolean existsByPerson_PersonIdAndMinRangeAnnualIncomeIsNotNull(Long personId);
}
