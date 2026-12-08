package com.phamphu.saas.modal;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "subscription_plan")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ID định danh duy nhất của gói đăng ký

    @Column(nullable = false)
    private String name; // Tên gói đăng ký (Starter, Basic, Premium, Enterprise...)

    private String description; // Mô tả thông tin và các tính năng của gói đăng ký

    @Column(nullable = false)
    private BigDecimal price; // Giá đăng ký gói dịch vụ

    @Column(nullable = false, name = "max_branches")
    private Integer maxBranches; // Số lượng chi nhánh tối đa mà Store được phép tạo

    @Column(nullable = false, name = "max_users")
    private Integer maxUsers; // Số lượng tài khoản nhân viên tối đa được phép tạo

    @Column(nullable = false, name = "max_products")
    private Integer maxProducts; // Số lượng sản phẩm tối đa được phép quản lý

    @Column(name = "enable_advanced_reports")
    private Boolean enableAdvancedReports; // Cho phép sử dụng báo cáo thống kê và phân tích nâng cao

    @Column(name = "enable_invoice_branding")
    private Boolean enableInvoiceBranding; // Cho phép tùy chỉnh mẫu hóa đơn theo thương hiệu của cửa hàng

    /**
     * Xác định gói Subscription có cho phép Store sử dụng chức năng quản lý kho hàng hay không.
     *
     * Nếu true:
     * - Cho phép theo dõi số lượng hàng hóa tồn kho.
     * - Cho phép quản lý nghiệp vụ nhập kho, xuất kho.
     * - Cho phép điều chỉnh và kiểm soát số lượng tồn kho.
     * - Cho phép theo dõi biến động hàng hóa trong kho.
     *
     * Nếu false:
     * - Store không được phép sử dụng module quản lý kho hàng.
     * - Không được truy cập các chức năng nhập kho, xuất kho và điều chỉnh tồn kho.
     *
     * Dùng để phân biệt các gói chỉ hỗ trợ bán hàng cơ bản với các gói
     * có tích hợp chức năng quản lý kho hàng.
     */
    @Column(name = "enable_inventory")
    private Boolean enableInventory;

    /**
     * Xác định gói Subscription có cho phép Store sử dụng chức năng bán hàng trực tuyến
     * thông qua các kênh thương mại điện tử hay không.
     *
     * Nếu true:
     * - Cho phép kết nối với các kênh bán hàng trực tuyến được hệ thống hỗ trợ.
     * - Cho phép đồng bộ thông tin sản phẩm giữa hệ thống POS và các kênh online.
     * - Cho phép tiếp nhận và quản lý đơn hàng từ các kênh bán hàng trực tuyến.
     * - Hỗ trợ mở rộng hoạt động kinh doanh ngoài phạm vi cửa hàng truyền thống.
     *
     * Nếu false:
     * - Store chỉ được sử dụng các chức năng bán hàng trực tiếp trên hệ thống POS.
     * - Không được sử dụng module bán hàng trực tuyến.
     *
     * Dùng để phân biệt các gói chỉ hỗ trợ bán hàng tại cửa hàng với các gói
     * hỗ trợ mở rộng hoạt động kinh doanh trên các kênh thương mại điện tử.
     */
    @Column(name = "enable_ecommerce")
    private Boolean enableEcommerce;

    /**
     * Xác định gói Subscription có cho phép Store sử dụng chức năng tích hợp
     * và kết nối với các hệ thống, ứng dụng hoặc dịch vụ bên thứ ba hay không.
     *
     * Nếu true:
     * - Cho phép cấu hình kết nối với các cổng thanh toán được hệ thống hỗ trợ.
     * - Cho phép tích hợp với dịch vụ vận chuyển.
     * - Cho phép kết nối với hệ thống hóa đơn điện tử.
     * - Cho phép đồng bộ dữ liệu với các nền tảng bên ngoài được hệ thống hỗ trợ.
     *
     * Nếu false:
     * - Store không được phép thiết lập hoặc sử dụng các chức năng tích hợp bên thứ ba.
     *
     * Lưu ý: Trường này chỉ xác định quyền sử dụng tính năng tích hợp.
     * Việc kết nối thực tế còn phụ thuộc vào các dịch vụ và API tích hợp
     * được hệ thống triển khai và hỗ trợ.
     */
    @Column(name = "enable_integrations")
    private Boolean enableIntegrations;

    @CreationTimestamp
    private LocalDateTime createdAt; // Thời điểm tạo gói đăng ký

    @UpdateTimestamp
    private LocalDateTime updatedAt; // Thời điểm cập nhật thông tin gói đăng ký
}
