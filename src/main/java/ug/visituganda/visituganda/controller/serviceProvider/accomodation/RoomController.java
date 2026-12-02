package ug.visituganda.visituganda.controller.serviceProvider.accomodation;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ug.visituganda.visituganda.common.BaseItemController;
import ug.visituganda.visituganda.common.BaseItemService;
import ug.visituganda.visituganda.dto.request.user_request.RoomRequest;
import ug.visituganda.visituganda.entity.User;
import ug.visituganda.visituganda.modal.accomodation.Room;
import ug.visituganda.visituganda.service.serviceProvider.accomodation.RoomService;


import java.util.List;

@RestController
@RequestMapping("/api/v1/rooms")
@CrossOrigin(origins = "*")
public class RoomController extends BaseItemController<Room, RoomRequest> {

    private final RoomService service;

    public RoomController(RoomService service) {
        this.service = service;
    }

    @Override
    protected BaseItemService<Room, RoomRequest> service() {
        return service;
    }

    // POST /api/v1/rooms  (all GET endpoints are inherited from BaseItemController)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('BUSINESS')")
    public ResponseEntity<Room> create(@ModelAttribute RoomRequest request,
                                      @RequestParam(required = false) List<MultipartFile> images,
                                      @AuthenticationPrincipal User user) {
        return createItem(request, images, user);
    }
}
