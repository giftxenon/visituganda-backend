package ug.visituganda.visituganda.controller.serviceProvider.taxi;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ug.visituganda.visituganda.common.BaseItemController;
import ug.visituganda.visituganda.common.BaseItemService;
import ug.visituganda.visituganda.dto.request.user_request.TaxiRequest;
import ug.visituganda.visituganda.entity.User;
import ug.visituganda.visituganda.modal.taxi.Taxi;
import ug.visituganda.visituganda.service.serviceProvider.taxi.TaxiService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/taxis")
@CrossOrigin(origins = "*")
public class TaxiController extends BaseItemController<Taxi, TaxiRequest> {

    private final TaxiService service;

    public TaxiController(TaxiService service) {
        this.service = service;
    }

    @Override
    protected BaseItemService<Taxi, TaxiRequest> service() {
        return service;
    }

    // POST /api/v1/taxis  (all GET endpoints are inherited from BaseItemController)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('BUSINESS')")
    public ResponseEntity<Taxi> create(@ModelAttribute TaxiRequest request,
                                      @RequestParam(required = false) List<MultipartFile> images,
                                      @AuthenticationPrincipal User user) {
        return createItem(request, images, user);
    }
}
