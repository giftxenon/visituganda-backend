package ug.visituganda.visituganda.dto.request.user_request;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ug.visituganda.visituganda.common.BaseItemRequest;
import ug.visituganda.visituganda.modal.attraction.Tour;

/** Form fields for posting a Tour. Names match the frontend form (verticalForms.js). */
@Getter
@Setter
public class TourRequest extends BaseItemRequest<Tour> {

    private Double costPerPerson;
    private String duration;

    @Override
    public Tour toEntity() {
        Tour item = new Tour();
        item.setCostPerPerson(costPerPerson);
        item.setDuration(duration);
        return item;
    }

    @Override
    public void validate() {
        if (costPerPerson == null || costPerPerson < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cost per person is required");
        }
    }
}
