package ug.visituganda.visituganda.common;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Fields every use case shares. Each use case extends this and adds its own fields.
 * Mapped to columns in the child's table (no table of its own).
 */
@MappedSuperclass
@Getter
@Setter
public abstract class BaseItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 500)
    private String description;

    private Double rating;

    @Column(length = 1000)
    private String about;

    @Column(name = "company_id")
    private Long companyId;
}
