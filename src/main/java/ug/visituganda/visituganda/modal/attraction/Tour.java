package ug.visituganda.visituganda.modal.attraction;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import ug.visituganda.visituganda.common.BaseItem;

@Entity
@Table(name = "tours")
@Getter
@Setter
public class Tour extends BaseItem {

    private Double costPerPerson;
    private String duration;
}
