package in.samthecoder.matrimonial.repository;

import in.samthecoder.matrimonial.model.context.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // This is used by UserDetailsServiceImpl during login
    Optional<User> findByEmail(String email);

    // Useful for checking if an email is already taken during signup
    Boolean existsByEmail(String email);
}