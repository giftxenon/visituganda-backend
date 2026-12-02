package ug.visituganda.visituganda.common;

import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import ug.visituganda.visituganda.entity.User;
import ug.visituganda.visituganda.entity.company.CompanyRegister;
import ug.visituganda.visituganda.repository.serviceProvider.CompanyRegisterRepository;

import java.io.IOException;
import java.util.List;

/**
 * All the logic for creating and reading items, written once.
 * A use case only has to extend this and pass its repository and ItemType.
 */
public abstract class BaseItemService<T extends BaseItem, R extends BaseItemRequest<T>> {

    private static final int MAX_IMAGES = 4;

    private final ItemRepository<T> repository;
    private final ItemImageRepository imageRepository;
    private final CompanyRegisterRepository companyRepository;
    private final ItemType itemType;

    protected BaseItemService(ItemRepository<T> repository,
                              ItemImageRepository imageRepository,
                              CompanyRegisterRepository companyRepository,
                              ItemType itemType) {
        this.repository = repository;
        this.imageRepository = imageRepository;
        this.companyRepository = companyRepository;
        this.itemType = itemType;
    }

    @Transactional
    public T create(R request, List<MultipartFile> images, User owner) {
        if (request.getTitle() == null || request.getTitle().isBlank()) {
            throw badRequest("Title is required");
        }
        if (request.getRating() != null && (request.getRating() < 0 || request.getRating() > 5)) {
            throw badRequest("Rating must be between 0 and 5");
        }
        request.validate();

        List<MultipartFile> files = images == null
                ? List.of()
                : images.stream().filter(f -> !f.isEmpty()).toList();
        if (files.size() > MAX_IMAGES) {
            throw badRequest("Maximum " + MAX_IMAGES + " images allowed");
        }
        for (MultipartFile file : files) {
            String type = file.getContentType();
            if (type == null || !type.startsWith("image/")) {
                throw badRequest("Only image files are allowed");
            }
        }

        CompanyRegister company = companyRepository.findByOwnerId(owner.getId())
                .orElseThrow(() -> badRequest("Register your business before posting items"));

        T item = request.toEntity();
        item.setTitle(request.getTitle().trim());
        item.setDescription(request.getDescription());
        item.setRating(request.getRating() != null ? request.getRating() : 0.0);
        item.setAbout(request.getAbout());
        item.setCompanyId(company.getId());
        T saved = repository.save(item);

        for (MultipartFile file : files) {
            ItemImage image = new ItemImage();
            image.setItemType(itemType);
            image.setItemId(saved.getId());
            image.setImageFileName(file.getOriginalFilename());
            image.setContentType(file.getContentType());
            try {
                image.setImageData(file.getBytes());
            } catch (IOException e) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Could not read the uploaded image");
            }
            imageRepository.save(image);
        }
        return saved;
    }

    @Transactional(readOnly = true)
    public List<T> getAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public T getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item not found"));
    }

    @Transactional(readOnly = true)
    public List<T> getByCompany(Long companyId) {
        return repository.findByCompanyId(companyId);
    }

    @Transactional(readOnly = true)
    public List<T> getMine(User owner) {
        CompanyRegister company = companyRepository.findByOwnerId(owner.getId())
                .orElseThrow(() -> badRequest("Register your business first"));
        return repository.findByCompanyId(company.getId());
    }

    @Transactional(readOnly = true)
    public List<Long> getImageIds(Long itemId) {
        return imageRepository.findIds(itemType, itemId);
    }

    @Transactional(readOnly = true)
    public ItemImage getImage(Long imageId) {
        return imageRepository.findByIdAndItemType(imageId, itemType)
                .filter(img -> img.getImageData() != null)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Image not found"));
    }

    private static ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
