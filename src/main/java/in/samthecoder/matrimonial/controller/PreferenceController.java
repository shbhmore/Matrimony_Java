package in.samthecoder.matrimonial.controller;

import in.samthecoder.matrimonial.model.preference.PartnerPreference;
import in.samthecoder.matrimonial.services.PreferenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/v1/biodata")
@RequiredArgsConstructor
public class PreferenceController {

    private PreferenceService preferenceService;

    public ResponseEntity<?> setMatchPreference(Authentication authentication,
                                                @RequestBody PartnerPreference preference){
        if(authentication!=null){
            return ResponseEntity.ok(preferenceService.setPartnerPreference(preference));
        }
        return ResponseEntity.ofNullable(null);
    }
}
