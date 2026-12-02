package ug.visituganda.visituganda.dto.request.user_request;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ug.visituganda.visituganda.common.BaseItemRequest;
import ug.visituganda.visituganda.modal.taxi.Taxi;

/** Form fields for posting a Taxi. Names match the frontend form (verticalForms.js). */
@Getter
@Setter
public class TaxiRequest extends BaseItemRequest<Taxi> {

    private Double costPerRide;
    private Integer seating;
    private String vechicleNumber;

    @Override
    public Taxi toEntity() {
        Taxi item = new Taxi();
        item.setCostPerRide(costPerRide);
        item.setSeating(seating);
        item.setVechicleNumber(vechicleNumber);
        return item;
    }

    @Override
    public void validate() {
        if (costPerRide == null || costPerRide < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cost per ride is required");
        }
    }
}
