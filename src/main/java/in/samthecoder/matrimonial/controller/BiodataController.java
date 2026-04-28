package in.samthecoder.matrimonial.controller;

import in.samthecoder.matrimonial.dto.SearchCriteria;
import in.samthecoder.matrimonial.model.BiodataRequest;
import in.samthecoder.matrimonial.model.BiodataResponse;
import in.samthecoder.matrimonial.model.context.User;
import in.samthecoder.matrimonial.services.BiodataService;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173") // For development, use specific Vercel URL for production
@RestController
@RequestMapping("/api/v1/biodata")
@RequiredArgsConstructor
public class BiodataController {

    private final BiodataService biodataService;

    /**
     * POST /api/v1/biodata/save
     * Creates or updates a full profile.
     */
    @PostMapping("/save")
    public ResponseEntity<BiodataResponse> saveOrUpdateProfile(@RequestBody BiodataRequest request) {
        BiodataResponse response = biodataService.saveOrUpdate(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    /**
     * GET /api/v1/biodata/{id}
     * Retrieves a full profile including nested Education, Profession, and Family details.
     */
    @GetMapping("/user")
    public ResponseEntity<BiodataResponse> getProfileByUser(Authentication authentication) {

        return ResponseEntity.ok(biodataService.getProfileByUser(authentication));
    }

    @PostMapping("/search")
    public ResponseEntity<Page<BiodataResponse>> searchProfiles(
            @RequestBody SearchCriteria criteria,
            @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(biodataService.searchProfiles(criteria, pageable));
    }



    /**
     * PATCH /api/v1/biodata/{id}/privacy
     * Toggles the profile visibility.
     */
    @PatchMapping("/{id}/privacy")
    public ResponseEntity<Void> updatePrivacy(
            @PathVariable Long id,
            @RequestParam boolean isPrivate) {
        biodataService.updatePrivacyStatus(id, isPrivate);
        return ResponseEntity.noContent().build();
    }
}
