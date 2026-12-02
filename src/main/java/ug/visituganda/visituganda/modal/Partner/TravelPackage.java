package ug.visituganda.visituganda.modal.Partner;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import ug.visituganda.visituganda.common.BaseItem;

@Entity
@Table(name = "travel_packages")
@Getter
@Setter
public class TravelPackage extends BaseItem {

    private Double costPerTrip;
    private String duration;
}
