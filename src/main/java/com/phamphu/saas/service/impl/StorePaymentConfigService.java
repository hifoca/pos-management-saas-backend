package com.phamphu.saas.service.impl;

import com.phamphu.saas.exception.ResourceNotFound;
import com.phamphu.saas.modal.Store;
import com.phamphu.saas.modal.StorePaymentConfig;
import com.phamphu.saas.repository.IStorePaymentConfigRepository;
import com.phamphu.saas.service.interfaces.IStorePaymentConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StorePaymentConfigService implements IStorePaymentConfigService {
    private final IStorePaymentConfigRepository storePaymentConfigRepository;

    @Override
    public StorePaymentConfig getPaymentSettingByStoreId(Long storeId) {
        Optional<StorePaymentConfig> paymentSettingOptional = storePaymentConfigRepository.findByStoreId(storeId);
        if(paymentSettingOptional.isEmpty()){
            throw new ResourceNotFound("Cửa hàng chưa cấu hình thanh toán");
        }
        return paymentSettingOptional.get();


    }

    @Override
    public StorePaymentConfig getPaymentSettingByAccounNumber(String accountNumber) {

        Optional<StorePaymentConfig> storePaymentConfig = storePaymentConfigRepository.findByAccountNumber(accountNumber);
        if(storePaymentConfig.isEmpty()){
            throw new ResourceNotFound("");
        }
        return storePaymentConfig.get();

    }

    @Override
    public StorePaymentConfig getPaymentSettingByStore(Store store) {
        Optional<StorePaymentConfig> storePaymentConfig = storePaymentConfigRepository.findByStore(store);

        if(storePaymentConfig.isEmpty()){
            throw new ResourceNotFound("");
        }
        return storePaymentConfig.get();



    }


}
