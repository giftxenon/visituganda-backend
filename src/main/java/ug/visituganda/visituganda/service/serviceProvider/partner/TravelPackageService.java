package ug.visituganda.visituganda.service.serviceProvider.partner;

import org.springframework.stereotype.Service;
import ug.visituganda.visituganda.common.BaseItemService;
import ug.visituganda.visituganda.common.ItemImageRepository;
import ug.visituganda.visituganda.common.ItemType;
import ug.visituganda.visituganda.dto.request.user_request.TravelPackageRequest;
import ug.visituganda.visituganda.modal.Partner.TravelPackage;
import ug.visituganda.visituganda.repository.serviceProvider.CompanyRegisterRepository;
import ug.visituganda.visituganda.repository.serviceProvider.partner.TravelPackageRepository;

@Service
public class TravelPackageService extends BaseItemService<TravelPackage, TravelPackageRequest> {

    public TravelPackageService(TravelPackageRepository repository,
                                ItemImageRepository imageRepository,
                                CompanyRegisterRepository companyRepository) {
        super(repository, imageRepository, companyRepository, ItemType.PARTNER);
    }
}
