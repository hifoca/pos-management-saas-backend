package com.phamphu.saas.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
@Builder
@Getter
public class SubscriptionPlanDTO {
    private Long id;


    private String name;
    // Tên gói đăng ký, ví dụ: Basic, Premium, Enterprise.

    private String description;
    // Mô tả tổng quan về gói đăng ký và các giá trị mà gói cung cấp.

    private Double price;
    // Giá đăng ký gói dịch vụ.

    private Integer maxBranches;
    // Số lượng chi nhánh tối đa mà Store được phép tạo theo gói đăng ký.

    private Integer maxUsers;
    // Số lượng tài khoản nhân viên tối đa mà Store được phép tạo theo gói đăng ký.

    private Integer maxProducts;
    // Số lượng sản phẩm tối đa mà Store được phép quản lý theo gói đăng ký.

    private Boolean enableAdvancedReports;
    // Xác định gói đăng ký có cho phép sử dụng chức năng báo cáo thống kê và phân tích nâng cao hay không.

    private Boolean enableInvoiceBranding;
    // Xác định gói đăng ký có cho phép tùy chỉnh mẫu hóa đơn theo thương hiệu của Store hay không.

    private Boolean enableInventory;
    // Xác định gói đăng ký có cho phép sử dụng chức năng quản lý kho hàng,
    // bao gồm theo dõi tồn kho, nhập kho, xuất kho và điều chỉnh số lượng hàng hóa hay không.

    private Boolean enableEcommerce;
    // Xác định gói đăng ký có cho phép sử dụng chức năng bán hàng trực tuyến,
    // bao gồm kết nối kênh bán hàng online, đồng bộ sản phẩm và quản lý đơn hàng trực tuyến hay không.

    private Boolean enableIntegrations;
    // Xác định gói đăng ký có cho phép tích hợp với các hệ thống và dịch vụ bên thứ ba
    // như cổng thanh toán, dịch vụ vận chuyển và hóa đơn điện tử hay không.


}
