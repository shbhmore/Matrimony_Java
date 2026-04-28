package in.samthecoder.matrimonial.services;

import in.samthecoder.matrimonial.model.preference.PartnerPreference;
import in.samthecoder.matrimonial.repository.PartnerPreferenceRepository;

public class PreferenceServiceImpl implements PreferenceService {

    private PartnerPreferenceRepository preferenceRepository;

    @Override
    public PartnerPreference setPartnerPreference(PartnerPreference preference){
        return preferenceRepository.save(preference);
    }
}
