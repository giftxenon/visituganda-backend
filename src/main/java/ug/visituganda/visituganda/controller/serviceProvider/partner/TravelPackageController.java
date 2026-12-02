package ug.visituganda.visituganda.controller.serviceProvider.partner;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ug.visituganda.visituganda.common.BaseItemController;
import ug.visituganda.visituganda.common.BaseItemService;
import ug.visituganda.visituganda.dto.request.user_request.TravelPackageRequest;
import ug.visituganda.visituganda.entity.User;
import ug.visituganda.visituganda.modal.Partner.TravelPackage;
import ug.visituganda.visituganda.service.serviceProvider.partner.TravelPackageService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/partners")
@CrossOrigin(origins = "*")
public class TravelPackageController extends BaseItemController<TravelPackage, TravelPackageRequest> {

    private final TravelPackageService service;

    public TravelPackageController(TravelPackageService service) {
        this.service = service;
    }

    @Override
    protected BaseItemService<TravelPackage, TravelPackageRequest> service() {
        return service;
    }

    // POST /api/v1/partners  (all GET endpoints are inherited from BaseItemController)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('BUSINESS')")
    public ResponseEntity<TravelPackage> create(@ModelAttribute TravelPackageRequest request,
                                      @RequestParam(required = false) List<MultipartFile> images,
                                      @AuthenticationPrincipal User user) {
        return createItem(request, images, user);
    }
}
