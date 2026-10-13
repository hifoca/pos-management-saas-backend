package com.phamphu.saas.service.interfaces;

import com.phamphu.saas.modal.StorePaymentConfig;

public interface IStorePaymentConfigService {
    StorePaymentConfig getPaymentSettingByStoreId(Long storeId);
}
