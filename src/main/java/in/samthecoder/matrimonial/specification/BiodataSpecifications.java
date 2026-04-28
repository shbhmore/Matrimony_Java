package in.samthecoder.matrimonial.specification;

import in.samthecoder.matrimonial.dto.SearchCriteria;
import in.samthecoder.matrimonial.model.BiodataResponse;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BiodataSpecifications {

    public static Specification<BiodataResponse> getByCriteria(SearchCriteria criteria) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // 1. Gender (Root -> PersonalInfo -> Person -> Gender)
            if (criteria.getGender() != null) {
                predicates.add(cb.equal(root.get("personalInfo").get("person").get("gender"), criteria.getGender()));
            }

            // 2. Age (Fixed Math)
            LocalDate now = LocalDate.now();
            if (criteria.getMinAge() != null) {
                // Min Age 22: They must be born ON OR BEFORE (Today - 22 years)
                LocalDate latestAllowedDob = now.minusYears(criteria.getMinAge());
                predicates.add(cb.lessThanOrEqualTo(root.get("personalInfo").get("person").get("dob"), latestAllowedDob));
            }
            if (criteria.getMaxAge() != null) {
                // Max Age 28: They must be born ON OR AFTER (Today - 28 years)
                LocalDate earliestAllowedDob = now.minusYears(criteria.getMaxAge());
                predicates.add(cb.greaterThanOrEqualTo(root.get("personalInfo").get("person").get("dob"), earliestAllowedDob));
            }

            // 3. Height (Double CM)
            if (criteria.getMinHeight() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("personalInfo").get("height"), criteria.getMinHeight()));
            }
            if (criteria.getMaxHeight() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("personalInfo").get("height"), criteria.getMaxHeight()));
            }

            // 4. Annual Income (The Double we fixed)
            if (criteria.getAnnualIncome()!=null) {
                predicates.add(cb.greaterThanOrEqualTo(
                        root.get("professionDetails").get("minRangeAnnualIncome"),
                        criteria.getAnnualIncome()
                ));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

}
