package com.phamphu.saas.mapper;

import com.phamphu.saas.dto.response.CategoryDTO;
import com.phamphu.saas.modal.Category;

public class CategoryMapper {

    public static CategoryDTO toDTO(Category category){
        return CategoryDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }
}
