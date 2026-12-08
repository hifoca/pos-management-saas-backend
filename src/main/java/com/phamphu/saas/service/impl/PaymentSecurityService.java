package com.phamphu.saas.service.impl;


import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Base64;
import java.util.Map;
@Service
public class PaymentSecurityService {

    //Hàm tạo chữ ký signature
    public String sign(String secretKeyMerchant, Map<String, String> fields){

        //Bước 1: ghép chuỗi field=value, nối bằng dấu phẩy
        StringBuilder signedText = new StringBuilder();
        int total = fields.size();   // tổng số field trong map
        int count = 0;
        for (Map.Entry<String, String> entry: fields.entrySet()){
            count++;
            signedText.append(entry.getKey()).append("=").append(entry.getValue());
            if(count < total){
                signedText.append(",");
            }
        }

        return signBase64(hmacSha256(signedText.toString(), secretKeyMerchant));
    }

    //Sử dụng thuật toán HmacSHA256 để tạo ra chữ ký dưới dạng một byte[]
    private byte[] hmacSha256(String data, String key) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Không tạo được chữ ký SePay", e);
        }
    }



    //Cách viết (chuyển đổi) mảng byte[] (chữ ký đó) thành dạng chuỗi ký tự
    private String signBase64(byte[] raw) {
        return Base64.getEncoder().encodeToString(raw);
    }
}
