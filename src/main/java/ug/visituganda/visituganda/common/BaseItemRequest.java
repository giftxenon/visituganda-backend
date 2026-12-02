package ug.visituganda.visituganda.common;

import lombok.Getter;
import lombok.Setter;

/**
 * The form fields every use case shares. Each use case adds its own fields,
 * turns them into an entity (toEntity) and checks them (validate).
 */
@Getter
@Setter
public abstract class BaseItemRequest<T extends BaseItem> {

    private String title;
    private String description;
    private Double rating;
    private String about;

    /** Build the use case's entity from its own fields. Shared fields are set by the service. */
    public abstract T toEntity();

    /** Check the use case's own fields (price etc). Throw ResponseStatusException(400) if invalid. */
    public void validate() {
    }
}
