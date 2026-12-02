package ug.visituganda.visituganda.common;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ItemImageRepository extends JpaRepository<ItemImage, Long> {

    /** Ids only, so listing an item's images does not load the image bytes. */
    @Query("select i.id from ItemImage i where i.itemType = :type and i.itemId = :itemId order by i.id")
    List<Long> findIds(@Param("type") ItemType type, @Param("itemId") Long itemId);

    Optional<ItemImage> findByIdAndItemType(Long id, ItemType type);
}
