package com.phamphu.saas.service.interfaces;


import com.phamphu.saas.dto.response.PageResponse;
import com.phamphu.saas.dto.response.ProductDTO;
import com.phamphu.saas.service.impl.CustomUserDetails;

import java.util.List;

public interface IProductService {
    PageResponse<List<ProductDTO>> searchProduct(Integer pageNo, String keyword, CustomUserDetails customUserDetails, String category);
}
