package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.response.PageResponse;
import com.phamphu.saas.dto.response.ProductDTO;
import com.phamphu.saas.dto.response.StoreDTO;
import com.phamphu.saas.exception.InValidException;
import com.phamphu.saas.mapper.ProductMapper;
import com.phamphu.saas.modal.Product;
import com.phamphu.saas.repository.IProductRepository;
import com.phamphu.saas.service.interfaces.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductService implements IProductService {

    private final IProductRepository productRepository;

    @Override
    public PageResponse<List<ProductDTO>> searchProduct(Integer pageNo, String keyword, CustomUserDetails customUserDetails, String category) {
        if(pageNo < 0){
            throw new InValidException("Page number must not be less than 0");
        }
        int pageSize = 9;
        if (keyword != null && keyword.isBlank()) {
            keyword = null;
        }

        if (category != null && category.isBlank()) {
            category = null;
        }
        Long storeId = customUserDetails.getUser().getStore().getId();
        Long branchId = customUserDetails.getUser().getBranch().getId();
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<ProductDTO> productPage = productRepository.search(keyword, category, storeId,branchId ,pageable);

        PageResponse<List<ProductDTO>> pageResponse = new PageResponse<>();
        List<ProductDTO> productListDTO = productPage.getContent();

        pageResponse.setItems(productListDTO);
        pageResponse.setPageNo(productPage.getNumber());
        pageResponse.setPageSize(productPage.getSize());
        pageResponse.setTotalPage(productPage.getTotalPages());

        return pageResponse;




    }
}
