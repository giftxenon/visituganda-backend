package ug.visituganda.visituganda.modal.taxi;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import ug.visituganda.visituganda.common.BaseItem;

@Entity
@Table(name = "taxis")
@Getter
@Setter
public class Taxi extends BaseItem {

    private Double costPerRide;
    private Integer seating;
    private String vechicleNumber;
}
