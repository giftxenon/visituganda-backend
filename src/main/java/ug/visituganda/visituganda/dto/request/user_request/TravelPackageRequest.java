package ug.visituganda.visituganda.dto.request.user_request;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ug.visituganda.visituganda.common.BaseItemRequest;
import ug.visituganda.visituganda.modal.Partner.TravelPackage;

/** Form fields for posting a TravelPackage. Names match the frontend form (verticalForms.js). */
@Getter
@Setter
public class TravelPackageRequest extends BaseItemRequest<TravelPackage> {

    private Double costPerTrip;
    private String duration;

    @Override
    public TravelPackage toEntity() {
        TravelPackage item = new TravelPackage();
        item.setCostPerTrip(costPerTrip);
        item.setDuration(duration);
        return item;
    }

    @Override
    public void validate() {
        if (costPerTrip == null || costPerTrip < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cost per trip is required");
        }
    }
}
