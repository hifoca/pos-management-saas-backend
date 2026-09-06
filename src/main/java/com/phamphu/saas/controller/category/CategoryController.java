package com.phamphu.saas.controller.category;

import com.phamphu.saas.dto.response.CategoryDTO;
import com.phamphu.saas.dto.response.ResponseData;
import com.phamphu.saas.service.impl.CustomUserDetails;
import com.phamphu.saas.service.interfaces.ICategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
@Tag(name = "Category", description = "APIs quản lý danh mục sản phẩm")
public class CategoryController {

    private final ICategoryService iCategoryService;

    @GetMapping
    @Operation(summary = "Lấy danh sách các danh mục sản phẩm", description = "Lấy danh sách các danh mục sản phẩm của cửa hàng hiện tại")
    public ResponseData<List<CategoryDTO>> getCategoryListByStoreId(@AuthenticationPrincipal CustomUserDetails customUserDetails){
        long storeId = customUserDetails.getUser().getStore().getId();
        List<CategoryDTO> categoryList = iCategoryService.getCategoryListByStoreId(storeId);
        return new ResponseData<>("Get category list success", categoryList, HttpStatus.OK.value());
    }
}