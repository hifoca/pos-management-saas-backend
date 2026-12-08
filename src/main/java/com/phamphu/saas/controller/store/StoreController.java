package com.phamphu.saas.controller.store;

import com.phamphu.saas.dto.request.CreateStoreRequest;
import com.phamphu.saas.dto.request.UpdateStoreProfileRequest;
import com.phamphu.saas.dto.response.PageResponse;
import com.phamphu.saas.dto.response.ResponseData;
import com.phamphu.saas.dto.response.StoreDTO;
import com.phamphu.saas.enums.StoreStatus;
import com.phamphu.saas.enums.StoreType;
import com.phamphu.saas.modal.Store;
import com.phamphu.saas.service.impl.CustomUserDetails;
import com.phamphu.saas.service.interfaces.IStoreService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/store")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Stores", description = "APIs quản lý cửa hàng")
public class StoreController {

    private final IStoreService storeService;


    @GetMapping("/me")
    @Operation(summary = "Lấy thông tin chi tiết của một cửa hàng")
    public ResponseData<StoreDTO> getMyStore(@AuthenticationPrincipal CustomUserDetails customUserDetails){
        log.info("Get my store request - userId={}", customUserDetails.getUser().getId());
        StoreDTO storeDTO = storeService.getMyStore(customUserDetails);
        log.info("Get my store success - userId={}, storeId={}",
                customUserDetails.getUser().getId(),
                storeDTO.getId());

        return new ResponseData<>("Get store success", storeDTO, HttpStatus.OK.value());


    }

    @PatchMapping("/me")
    @PreAuthorize("hasRole('OWNER')")
    @Operation(summary = "Cập nhật thông tin profile cửa hàng", description = "Cho phép chủ cửa hàng (OWNER) cập nhật thông tin profile của cửa hàng của mình. ")
    public ResponseData<StoreDTO> updateStoreProfile(@Valid @RequestBody UpdateStoreProfileRequest updateStoreProfileRequest,
                                                     @AuthenticationPrincipal CustomUserDetails customUserDetails){
        log.info("Update store profile request - userId={}",
                customUserDetails.getUser().getId());
        StoreDTO storeDTO = storeService.updateStoreProfile(updateStoreProfileRequest, customUserDetails);
        log.info("Update store profile success - userId={}, storeId={}",
                customUserDetails.getUser().getId(),
                storeDTO.getId());
        return new ResponseData<>("Update store success", storeDTO, HttpStatus.OK.value());
    }


    //API tạo Store
    public ResponseData<Store> createStore(@RequestBody @Valid CreateStoreRequest storeRequest){
        return new ResponseData<>("Create store is sccussful", storeService.createStore(storeRequest), HttpStatus.CREATED.value());

    }




    //API các Store cần phê duyệt -ADMIN

    //Thêm nhân viên vào Store -ADMIN AND OWNER

    @GetMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Lấy danh sách các cửa hàng", description = "Cho phép (ADMIN) lấy danh sách các cửa hàng, hỗ trợ tìm kiếm theo keyword, store status, store type và phân trang")
    public ResponseData<PageResponse<List<StoreDTO>>> getStores(@RequestParam(required = false, defaultValue = "0") Integer pageNo,
                                                              @RequestParam(required = false) String keyword, @RequestParam(required = false) StoreStatus storeStatus,
                                                              @RequestParam(required = false) StoreType storeType){
        log.info(
                "Get stores request - pageNo={}, keyword={}, status={}, type={}",
                pageNo,
                keyword,
                storeStatus,
                storeType
        );
        PageResponse<List<StoreDTO>> storeDTOPageResponse = storeService.getStores(pageNo, keyword, storeStatus, storeType);
        log.info("Get stores success - pageNo={}, totalElements={}, totalPages={}",
                pageNo,
                storeDTOPageResponse.getPageSize(),
                storeDTOPageResponse.getTotalPage());

        return new ResponseData<>("Get list store success", storeDTOPageResponse, HttpStatus.OK.value());

    }

    @GetMapping("{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Lấy thông tin chi tiết một cửa hàng", description = "Cho phép (ADMIN) lấy thông tin chi tiết của một cửa hàng")
    public ResponseData<StoreDTO> getStoreById(@PathVariable Long id){
        log.info("Get store by id request - storeId={}", id);
        StoreDTO storeDTO = storeService.getStoreProfile(id);
        log.info("Get store by id success - storeId={}", id);
        return new ResponseData<>("Get store success", storeDTO, HttpStatus.OK.value());
    }


    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Lấy danh sách các cửa hàng cần phê duyệt", description = "Cho phép (ADMIN) lấy danh sách các cửa hàng cần phê duyệt, hỗ trợ tìm kiếm theo keyword, phân trang")
    public ResponseData<PageResponse<List<StoreDTO>>> getPendingStores(@RequestParam(required = false) String keyword,
                                                                       @RequestParam(required = false, defaultValue = "0") Integer pageNo){
        log.info("Get pending stores request - pageNo={}, keyword={}", pageNo, keyword);
        PageResponse<List<StoreDTO>> storeDTOPageResponse = storeService.getPendingStores(keyword, pageNo);

        return new ResponseData<>("Get pending stores success", storeDTOPageResponse, HttpStatus.OK.value());

    }

    @PatchMapping("/status/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseData<StoreDTO> updateStoreStatusById(@PathVariable(name = "id") Long storeId){
        return new ResponseData<>("Update store is sccussful", storeService.updateStoreStatusById(storeId), HttpStatus.OK.value());

    }




































}
