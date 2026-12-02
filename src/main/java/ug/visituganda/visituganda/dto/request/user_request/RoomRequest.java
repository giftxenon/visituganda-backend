package ug.visituganda.visituganda.dto.request.user_request;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import ug.visituganda.visituganda.common.BaseItemRequest;
import ug.visituganda.visituganda.modal.accomodation.Room;

/** Form fields for posting a Room. Names match the frontend form (verticalForms.js). */
@Getter
@Setter
public class RoomRequest extends BaseItemRequest<Room> {

    private Double costPerNight;
    private Integer beds;
    private Integer guests;

    @Override
    public Room toEntity() {
        Room item = new Room();
        item.setCostPerNight(costPerNight);
        item.setBeds(beds);
        item.setGuests(guests);
        return item;
    }

    @Override
    public void validate() {
        if (costPerNight == null || costPerNight < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cost per night is required");
        }
    }
}
