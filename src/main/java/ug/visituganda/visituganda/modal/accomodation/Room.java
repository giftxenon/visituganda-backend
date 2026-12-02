package ug.visituganda.visituganda.modal.accomodation;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import ug.visituganda.visituganda.common.BaseItem;

@Entity
@Table(name = "rooms")
@Getter
@Setter
public class Room extends BaseItem {

    private Double costPerNight;
    private Integer beds;
    private Integer guests;
}
