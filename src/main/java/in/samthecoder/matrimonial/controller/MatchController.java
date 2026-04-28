package in.samthecoder.matrimonial.controller;

import in.samthecoder.matrimonial.model.BiodataResponse; // Assuming your logic is here
import in.samthecoder.matrimonial.model.context.User;
import in.samthecoder.matrimonial.repository.UserRepository;
import in.samthecoder.matrimonial.services.BiodataService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MatchController {

    private final BiodataService biodataService;
    private final UserRepository userRepository;

    @GetMapping("/matches")
    public ResponseEntity<?> getMatches(Authentication authentication) {
        String email = authentication.getName();

        User currentUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Find the user and their preferences based on the current user
        List<BiodataResponse> matches = biodataService.getTopMatchesForUser(currentUser.getUserId());

        return ResponseEntity.ok(matches);
    }
}