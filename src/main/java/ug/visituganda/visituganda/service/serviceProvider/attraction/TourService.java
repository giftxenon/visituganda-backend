package ug.visituganda.visituganda.service.serviceProvider.attraction;

import org.springframework.stereotype.Service;
import ug.visituganda.visituganda.common.BaseItemService;
import ug.visituganda.visituganda.common.ItemImageRepository;
import ug.visituganda.visituganda.common.ItemType;
import ug.visituganda.visituganda.dto.request.user_request.TourRequest;
import ug.visituganda.visituganda.modal.attraction.Tour;
import ug.visituganda.visituganda.repository.serviceProvider.CompanyRegisterRepository;
import ug.visituganda.visituganda.repository.serviceProvider.attraction.TourRepository;

@Service
public class TourService extends BaseItemService<Tour, TourRequest> {

    public TourService(TourRepository repository,
                       ItemImageRepository imageRepository,
                       CompanyRegisterRepository companyRepository) {
        super(repository, imageRepository, companyRepository, ItemType.ATTRACTION);
    }
}
