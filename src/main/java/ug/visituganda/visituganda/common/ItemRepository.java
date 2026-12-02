package ug.visituganda.visituganda.common;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;

/** Base repository. Each use case declares an empty interface that extends this. */
@NoRepositoryBean
public interface ItemRepository<T extends BaseItem> extends JpaRepository<T, Long> {

    List<T> findByCompanyId(Long companyId);
}
