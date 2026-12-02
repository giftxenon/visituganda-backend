package ug.visituganda.visituganda.repository.serviceProvider.attraction;

import org.springframework.stereotype.Repository;
import ug.visituganda.visituganda.common.ItemRepository;
import ug.visituganda.visituganda.modal.attraction.Tour;

@Repository
public interface TourRepository extends ItemRepository<Tour> {
}
