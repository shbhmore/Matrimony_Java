package in.samthecoder.matrimonial.repository;

import in.samthecoder.matrimonial.model.BiodataResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BiodataRepository extends JpaRepository<BiodataResponse, Long>, JpaSpecificationExecutor<BiodataResponse> {

    // Fetches everything in 1 query for the search list
    @EntityGraph(attributePaths = {"personalInfo", "professionDetails", "educationDetails"})
    Page<BiodataResponse> findAll(Specification<BiodataResponse> spec, Pageable pageable);

    // Precise fetch for full profile view
    @Query("SELECT b FROM BiodataResponse b " +
            "JOIN FETCH b.personalInfo pi " +
            "JOIN FETCH pi.person " +
            "LEFT JOIN FETCH b.professionDetails pd " +
            "LEFT JOIN FETCH b.familyDetails fd " +
            "WHERE b.biodataId = :id")
    Optional<BiodataResponse> findByIdWithAllDetails(@Param("id") Long id);

    @Query("SELECT b FROM BiodataResponse b WHERE b.personalInfo.person.personId = :personId")
    Optional<BiodataResponse> findByPersonId(@Param("personId") Long personId);

    @Modifying
    @Query("UPDATE BiodataResponse b SET b.isPrivate = :status WHERE b.biodataId = :id")
    void updatePrivacyStatus(@Param("id") Long id, @Param("status") boolean status);

}