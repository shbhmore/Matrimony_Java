package in.samthecoder.matrimonial.repository;

import in.samthecoder.matrimonial.model.biodata.PersonalInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface PersonalInfoRepository extends JpaRepository<PersonalInfo, Long> {

    /**
     * Fetches PersonalInfo and the linked Person in one query.
     * Prevents the N+1 problem when displaying profile headers.
     */
    @Query("SELECT p FROM PersonalInfo p JOIN FETCH p.person WHERE p.personalInfoId = :id")
    Optional<PersonalInfo> findByIdWithPerson(@Param("id") Long id);

    /**
     * Finds physical info by the core Person ID.
     * Essential for the saveOrUpdate logic in BiodataService.
     */
    @Query("SELECT p FROM PersonalInfo p WHERE p.person.personId = :personId")
    Optional<PersonalInfo> findByPersonId(@Param("personId") Long personId);

    /**
     * Optimized check to see if physical details are filled.
     * Used for completion score calculations.
     */
    boolean existsByPerson_PersonId(Long personId);
}
