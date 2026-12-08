package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.response.CategoryDTO;
import com.phamphu.saas.mapper.CategoryMapper;
import com.phamphu.saas.modal.Category;
import com.phamphu.saas.repository.ICategoryRepository;
import com.phamphu.saas.service.interfaces.ICategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService {

    private final ICategoryRepository categoryRepository;

    @Override
    public List<CategoryDTO> getCategoryListByStoreId(Long storeId) {
        List<Category> categoryList = categoryRepository.getCategoryListByStoreId(storeId);
        List<CategoryDTO> categoryDTOList = new ArrayList<>();
        for(Category category: categoryList){
            categoryDTOList.add(CategoryMapper.toDTO(category));
        }
        return categoryDTOList;

    }
}
