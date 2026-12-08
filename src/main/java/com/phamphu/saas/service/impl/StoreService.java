package com.phamphu.saas.service.impl;

import com.phamphu.saas.dto.request.CreateStoreRequest;
import com.phamphu.saas.dto.request.UpdateStoreProfileRequest;
import com.phamphu.saas.dto.response.PageResponse;
import com.phamphu.saas.dto.response.StoreDTO;
import com.phamphu.saas.enums.StoreStatus;
import com.phamphu.saas.enums.StoreType;
import com.phamphu.saas.exception.InValidException;
import com.phamphu.saas.exception.ResourceNotFound;
import com.phamphu.saas.mapper.StoreMapper;
import com.phamphu.saas.modal.Store;
import com.phamphu.saas.repository.IStoreRepository;
import com.phamphu.saas.service.interfaces.IStoreService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class StoreService implements IStoreService {
    private final IStoreRepository storeRepository;
    @Override
    public StoreDTO getMyStore(CustomUserDetails customUserDetails) {
        Long storeId = customUserDetails.getUser().getStore().getId();
        log.info("================================================");
        log.info("STORE ID = {}", storeId);
        log.info("================================================");

        Optional<Store> optionalStore  =  storeRepository.findById(storeId);
        if (optionalStore.isPresent()){
            return StoreMapper.toDTO(optionalStore.get());
        }else{
            throw new ResourceNotFound("Store not found");
        }
    }

    @Override
    public StoreDTO updateStoreProfile(UpdateStoreProfileRequest updateStoreProfileRequest, CustomUserDetails customUserDetails) {
        Long storeId = customUserDetails.getUser().getStore().getId();
        Optional<Store> optionalStore  =  storeRepository.findById(storeId);
        if (optionalStore.isPresent()){
            Store savedStore = optionalStore.get();
            savedStore.setBrand(updateStoreProfileRequest.getBrand());
            savedStore.setDescription(updateStoreProfileRequest.getDescription());
            savedStore.setLogoUrl(updateStoreProfileRequest.getLogoUrl());
            savedStore.setContactEmail(updateStoreProfileRequest.getContactEmail());
            savedStore.setContactPhone(updateStoreProfileRequest.getContactPhone());
            Store updateStore = storeRepository.save(savedStore);
            return StoreMapper.toDTO(updateStore);


        }else{
            throw new ResourceNotFound("Store not found");
        }

    }

    @Override
    public PageResponse<List<StoreDTO>> getStores(Integer pageNo, String keyword, StoreStatus storeStatus, StoreType storeType) {
        if(pageNo < 0){
            throw new InValidException("Page number must not be less than 0");
        }
        int pageSize = 10;
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<Store> storePage = storeRepository.search(keyword, storeStatus, storeType, pageable);
        List<Store> storeList = storePage.getContent();
        List<StoreDTO> storeDTO = new ArrayList<>();
        for (Store store: storeList){
            storeDTO.add(StoreMapper.toDTO(store));
        }
        PageResponse<List<StoreDTO>> pageResponse = new PageResponse<>();
        pageResponse.setItems(storeDTO);
        pageResponse.setPageNo(storePage.getNumber());
        pageResponse.setPageSize(storePage.getSize());
        pageResponse.setTotalPage(storePage.getTotalPages());
        return pageResponse;

    }



    @Override
    public StoreDTO getStoreProfile(Long id) {
        Store store = findStoreById(id);
        return StoreMapper.toDTO(store);
    }

    @Override
    public Store findStoreById(Long id) {
        Optional<Store> optionalStore = storeRepository.findById(id);
        if (optionalStore.isPresent()){
            return optionalStore.get();
        } else{
            throw new ResourceNotFound("Store not found with id: " + id);
        }
    }

    @Override
    public PageResponse<List<StoreDTO>> getPendingStores(String keyword, Integer pageNo) {
        int pageSize = 10;
        if(pageNo < 0){
            throw new InValidException("Page number must not be less than 0");
        }
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<Store> storePage = storeRepository.search(keyword, StoreStatus.PENDING, null, pageable);
        List<Store> storeList = storePage.getContent();
        List<StoreDTO> storeDTO = new ArrayList<>();
        for (Store store: storeList){
            storeDTO.add(StoreMapper.toDTO(store));
        }
        PageResponse<List<StoreDTO>> pageResponse = new PageResponse<>();
        pageResponse.setItems(storeDTO);
        pageResponse.setPageNo(storePage.getNumber());
        pageResponse.setPageSize(storePage.getSize());
        pageResponse.setTotalPage(storePage.getTotalPages());
        return pageResponse;



    }

    @Override
    public Store createStore(CreateStoreRequest storeRequest) {
      return storeRepository.save(StoreMapper.toEntity(storeRequest));

    }

    @Override
    public StoreDTO updateStoreStatusById(Long storeId) {
        /**Tìm xem có store nào như thế không dự trên cái id */

        Store store = findStoreById(storeId);
        store.setStatus(StoreStatus.ACTIVE);
        Store updatedStore = storeRepository.save(store);

        /** Gửi email về store đó thông báo đã kích hoạt - sau phát triển thêm*/
        /**Trả thông tin StoreDTO về để FE cập nhật */
        return StoreMapper.toDTO(updatedStore);



    }


}
