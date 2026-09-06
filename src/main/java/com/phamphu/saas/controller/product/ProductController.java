package com.phamphu.saas.controller.product;

import com.phamphu.saas.dto.response.PageResponse;
import com.phamphu.saas.dto.response.ProductDTO;
import com.phamphu.saas.dto.response.ResponseData;
import com.phamphu.saas.service.impl.CustomUserDetails;
import com.phamphu.saas.service.interfaces.IProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Product", description = "APIs quản lý sản phẩm")
public class ProductController {
    private final IProductService productService;


    @Operation(
            summary = "Lấy danh sách sản phẩm",
            description = "Lấy danh sách sản phẩm của cửa hàng và chi nhánh hiện tại, hỗ trợ tìm kiếm theo từ khóa, lọc theo danh mục và phân trang."
    )
    @GetMapping("")
    public ResponseData<PageResponse<List<ProductDTO>>> getProductListByStoreId(
            @Parameter(hidden = true)
            @AuthenticationPrincipal CustomUserDetails customUserDetails,

            @Parameter(
                    description = "Từ khóa tìm kiếm sản phẩm",
                    example = "iPhone"
            )
            @RequestParam(required = false)
            String keyword,

            @Parameter(
                    description = "Số trang, bắt đầu từ 0",
                    example = "0"
            )
            @RequestParam(required = false, defaultValue = "0")
            Integer page,

            @Parameter(
                    description = "Tên danh mục sản phẩm",
                    example = "Electronics"
            )
            @RequestParam(required = false)
            String category) {



        log.info(
                "Get product request - page={}, keyword={}, category={}",
                page,
                keyword,
                category
        );

        PageResponse<List<ProductDTO>> productDTOList =
                productService.searchProduct(page, keyword, customUserDetails, category);

        log.info(
                "Get products success - pageNo={}, totalElements={}, totalPages={}",
                page,
                productDTOList.getPageSize(),
                productDTOList.getTotalPage()
        );

        return new ResponseData<>(
                "Get product list successfully",
                productDTOList,
                HttpStatus.OK.value()
        );
    }


}
