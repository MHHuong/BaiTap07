package vn.host.service;

import org.springframework.data.domain.*;
import vn.host.entity.Category;

import java.util.Optional;

public interface CategoryService {
    Page<Category> search(String keyword, Pageable pageable);
    Category save(Category c);
    Optional<Category> findById(Long id);
    void deleteById(Long id);
}