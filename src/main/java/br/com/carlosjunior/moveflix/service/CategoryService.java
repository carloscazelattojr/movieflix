package br.com.carlosjunior.moveflix.service;

import br.com.carlosjunior.moveflix.entity.Category;
import br.com.carlosjunior.moveflix.mapper.CategoryMapper;
import br.com.carlosjunior.moveflix.repository.CategoryRepository;
import br.com.carlosjunior.moveflix.request.CategoryRequest;
import br.com.carlosjunior.moveflix.response.CategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repository;

    public List<CategoryResponse> findAll() {
        List<Category> categories = repository.findAll();
        return categories.stream().map(CategoryMapper::toResponse).toList();
    }

    public CategoryResponse save(CategoryRequest categoryResponse) {
        Category category = CategoryMapper.toCategory(categoryResponse);
        return CategoryMapper.toResponse(repository.save(category));
    }

    public Optional<CategoryResponse> findById(Long id) {
        Optional<Category> category = repository.findById(id);
        return category.map(CategoryMapper::toResponse);
    }

    public Optional<Category> findByIdEntity(Long id) {
        return repository.findById(id);
    }

    public void deleteById(Long id) {

        repository.deleteById(id);
    }
}
