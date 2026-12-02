package ug.visituganda.visituganda.common;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/** One image row for any use case. itemType + itemId say which item it belongs to. */
@Entity
@Table(name = "item_images",
        indexes = @Index(name = "idx_item_images_item", columnList = "item_type,item_id"))
@Getter
@Setter
public class ItemImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "item_type", nullable = false, length = 20)
    private ItemType itemType;

    @Column(name = "item_id", nullable = false)
    private Long itemId;

    @JsonIgnore
    @Column(name = "image_data", columnDefinition = "bytea")
    private byte[] imageData;

    @Column(name = "image_file_name")
    private String imageFileName;

    @Column(name = "content_type", length = 100)
    private String contentType;
}
