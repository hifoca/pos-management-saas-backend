package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.dto.response.CategoryDTO;
import com.phamphu.saas.service.impl.CustomUserDetails;

import java.util.List;

public interface ICategoryService {

    List<CategoryDTO> getCategoryListByStoreId(Long storeId);
}
