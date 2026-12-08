package com.phamphu.saas.enums;

public enum PointTransactionType {
    /** Tích điểm: khách hàng được cộng điểm (ví dụ: khi mua hàng, thanh toán đơn). */
    EARN,

    /** Đổi điểm: khách hàng dùng điểm để đổi quà hoặc giảm giá, làm giảm số điểm hiện có. */
    REDEEM,

    /** Hoàn điểm: trả lại điểm cho khách hàng (ví dụ: khi hủy đơn hoặc đơn bị hoàn trả).
    REFUND,

    /** Điều chỉnh điểm: nhân viên/quản trị viên chỉnh tay để sửa sai hoặc xử lý trường hợp đặc biệt (có thể cộng hoặc trừ). */
    ADJUST



    }
