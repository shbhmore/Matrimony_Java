package in.samthecoder.matrimonial.services;

import in.samthecoder.matrimonial.dto.SearchCriteria;
import in.samthecoder.matrimonial.model.BiodataRequest;
import in.samthecoder.matrimonial.model.BiodataResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface BiodataService {

    /**
     * Creates or updates the full profile.
     * In Big Data, we often use a "Save-as-you-go" approach.
     */
    BiodataResponse saveOrUpdate(BiodataRequest request);

    @Transactional(readOnly = true)
    BiodataResponse getProfileByUser(Authentication authentication);

    /**
     * Dynamic Search using the Specifications we built.
     * Supports pagination to ensure we don't crash on millions of rows.
     */
    Page<BiodataResponse> searchProfiles(SearchCriteria criteria, Pageable pageable);

    /**
     * Calculates how 'complete' a profile is (0-100%).
     * Used for ranking profiles in search results.
     */
    int calculateCompletionScore(Long biodataId);

    /**
     * Toggles profile visibility (Privacy Mode).
     */
    void updatePrivacyStatus(Long biodataId, boolean isPrivate);

    /**
     * Returns a list of 'Matches' based on the user's preferences.
     */
    List<BiodataResponse> getTopMatchesForUser(Long currentUserId);
}