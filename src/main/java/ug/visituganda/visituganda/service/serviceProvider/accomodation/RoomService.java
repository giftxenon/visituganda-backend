package ug.visituganda.visituganda.service.serviceProvider.accomodation;

import org.springframework.stereotype.Service;
import ug.visituganda.visituganda.common.BaseItemService;
import ug.visituganda.visituganda.common.ItemImageRepository;
import ug.visituganda.visituganda.common.ItemType;
import ug.visituganda.visituganda.dto.request.user_request.RoomRequest;
import ug.visituganda.visituganda.modal.accomodation.Room;
import ug.visituganda.visituganda.repository.serviceProvider.CompanyRegisterRepository;
import ug.visituganda.visituganda.repository.serviceProvider.accomodation.RoomRepository;

@Service
public class RoomService extends BaseItemService<Room, RoomRequest> {

    public RoomService(RoomRepository repository,
                       ItemImageRepository imageRepository,
                       CompanyRegisterRepository companyRepository) {
        super(repository, imageRepository, companyRepository, ItemType.ROOM);
    }
}
