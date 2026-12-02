package ug.visituganda.visituganda.service.serviceProvider.taxi;

import org.springframework.stereotype.Service;
import ug.visituganda.visituganda.common.BaseItemService;
import ug.visituganda.visituganda.common.ItemImageRepository;
import ug.visituganda.visituganda.common.ItemType;
import ug.visituganda.visituganda.dto.request.user_request.TaxiRequest;
import ug.visituganda.visituganda.modal.taxi.Taxi;
import ug.visituganda.visituganda.repository.serviceProvider.CompanyRegisterRepository;
import ug.visituganda.visituganda.repository.serviceProvider.taxi.TaxiRepository;

@Service
public class TaxiService extends BaseItemService<Taxi, TaxiRequest> {

    public TaxiService(TaxiRepository repository,
                       ItemImageRepository imageRepository,
                       CompanyRegisterRepository companyRepository) {
        super(repository, imageRepository, companyRepository, ItemType.TAXI);
    }
}
