package br.com.carlosjunior.moveflix.mapper;

import br.com.carlosjunior.moveflix.entity.Category;
import br.com.carlosjunior.moveflix.request.CategoryRequest;
import br.com.carlosjunior.moveflix.response.CategoryResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {

    public static Category toCategory(CategoryRequest request) {
        return Category.builder()
                .name(request.name())
                .build();
    }

    public static CategoryResponse toResponse(Category response) {
        return CategoryResponse
                .builder()
                .id(response.getId())
                .name(response.getName())
                .build();
    }

}

