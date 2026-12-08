package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.modal.Store;
import com.phamphu.saas.modal.StorePaymentConfig;

public interface IStorePaymentConfigService {
    StorePaymentConfig getPaymentSettingByStoreId(Long storeId);
    StorePaymentConfig getPaymentSettingByAccounNumber(String accountNumber);
    StorePaymentConfig getPaymentSettingByStore(Store store);
}
