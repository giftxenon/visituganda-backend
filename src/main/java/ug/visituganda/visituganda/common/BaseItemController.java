package ug.visituganda.visituganda.common;

import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;
import ug.visituganda.visituganda.entity.User;

import java.time.Duration;
import java.util.List;

/**
 * The read endpoints, written once. The create endpoint lives in each use case's
 * controller (a 4-line method) because Spring cannot bind a form to a generic type;
 * that method just calls createItem(...) below.
 */
public abstract class BaseItemController<T extends BaseItem, R extends BaseItemRequest<T>> {

    protected abstract BaseItemService<T, R> service();

    protected ResponseEntity<T> createItem(R request, List<MultipartFile> images, User user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service().create(request, images, user));
    }

    @GetMapping
    public List<T> getAll() {
        return service().getAll();
    }

    @GetMapping("/{id}")
    public T getOne(@PathVariable Long id) {
        return service().getById(id);
    }

    @GetMapping("/company/{companyId}")
    public List<T> getByCompany(@PathVariable Long companyId) {
        return service().getByCompany(companyId);
    }

    @GetMapping("/my-items")
    @PreAuthorize("hasRole('BUSINESS')")
    public List<T> getMine(@AuthenticationPrincipal User user) {
        return service().getMine(user);
    }

    @GetMapping("/{id}/images")
    public List<Long> getImageIds(@PathVariable Long id) {
        return service().getImageIds(id);
    }

    @GetMapping("/images/{imageId}")
    public ResponseEntity<byte[]> getImage(@PathVariable Long imageId) {
        ItemImage image = service().getImage(imageId);
        MediaType type = image.getContentType() != null
                ? MediaType.parseMediaType(image.getContentType())
                : MediaType.IMAGE_JPEG;
        return ResponseEntity.ok()
                .contentType(type)
                .cacheControl(CacheControl.maxAge(Duration.ofDays(1)))
                .body(image.getImageData());
    }
}