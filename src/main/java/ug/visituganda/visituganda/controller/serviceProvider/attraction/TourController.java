package ug.visituganda.visituganda.controller.serviceProvider.attraction;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ug.visituganda.visituganda.common.BaseItemController;
import ug.visituganda.visituganda.common.BaseItemService;
import ug.visituganda.visituganda.dto.request.user_request.TourRequest;
import ug.visituganda.visituganda.entity.User;
import ug.visituganda.visituganda.modal.attraction.Tour;
import ug.visituganda.visituganda.service.serviceProvider.attraction.TourService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/attractions")
@CrossOrigin(origins = "*")
public class TourController extends BaseItemController<Tour, TourRequest> {

    private final TourService service;

    public TourController(TourService service) {
        this.service = service;
    }

    @Override
    protected BaseItemService<Tour, TourRequest> service() {
        return service;
    }

    // POST /api/v1/attractions  (all GET endpoints are inherited from BaseItemController)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('BUSINESS')")
    public ResponseEntity<Tour> create(@ModelAttribute TourRequest request,
                                      @RequestParam(required = false) List<MultipartFile> images,
                                      @AuthenticationPrincipal User user) {
        return createItem(request, images, user);
    }
}
