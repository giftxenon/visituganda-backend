package ug.visituganda.visituganda.controller.serviceProvider;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ug.visituganda.visituganda.entity.User;
import ug.visituganda.visituganda.entity.company.CompanyRegister;
import ug.visituganda.visituganda.repository.serviceProvider.CompanyRegisterRepository;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/businesses")
public class MyCompanyController {

    private final CompanyRegisterRepository companyRegisterRepository;

    public MyCompanyController(CompanyRegisterRepository companyRegisterRepository) {
        this.companyRegisterRepository = companyRegisterRepository;
    }

    // Safe copy of the company for the browser (no owner, no password hash)
    public record CompanyProfile(
            Long id, String companyName, String location, String phone, String email,
            String operatingHours, String description, Double rating, String logoFileName,
            String category, LocalDateTime createdAt, LocalDateTime updatedAt) {

        static CompanyProfile from(CompanyRegister c) {
            return new CompanyProfile(
                    c.getId(), c.getCompanyName(), c.getLocation(), c.getPhone(), c.getEmail(),
                    c.getOperatingHours(), c.getDescription(), c.getRating(), c.getLogoFileName(),
                    c.getCategory() == null ? null : c.getCategory().name(),
                    c.getCreatedAt(), c.getUpdatedAt());
        }
    }

    @GetMapping("/me")
    @PreAuthorize("hasRole('BUSINESS')")
    public ResponseEntity<?> myCompany(@AuthenticationPrincipal User user) {
        return companyRegisterRepository.findByOwnerId(user.getId())
                .<ResponseEntity<?>>map(c -> ResponseEntity.ok(CompanyProfile.from(c)))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("No company registered"));
    }
}