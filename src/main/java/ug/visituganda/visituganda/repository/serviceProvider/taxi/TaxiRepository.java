package ug.visituganda.visituganda.repository.serviceProvider.taxi;

import org.springframework.stereotype.Repository;
import ug.visituganda.visituganda.common.ItemRepository;
import ug.visituganda.visituganda.modal.taxi.Taxi;


@Repository
public interface TaxiRepository extends ItemRepository<Taxi> {
}
