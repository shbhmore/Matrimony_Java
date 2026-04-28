package in.samthecoder.matrimonial.repository;

import in.samthecoder.matrimonial.model.personal.Gender;
import in.samthecoder.matrimonial.model.personal.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    /**
     * Finds a person by their unique email or phone.
     * Crucial for login and registration flows.
     */
    Optional<Person> findByEmail(String email);

    /**
     * Big Data Search: Finds people born within a specific range.
     * This is much faster than calculating 'age' inside a SQL function.
     */
    List<Person> findByDobBetween(LocalDate start, LocalDate end);

    /**
     * Efficiently checks if an email is already registered.
     */
    boolean existsByEmail(String email);

    /**
     * Fetches only the gender of a user.
     * Used for quick validation in the matching algorithm.
     */
    @Query("SELECT p.gender FROM Person p WHERE p.personId = :id")
    Gender findGenderById(@Param("id") Long id);
}
