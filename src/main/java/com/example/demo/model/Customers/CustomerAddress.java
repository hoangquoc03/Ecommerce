package com.example.demo.model.Customers;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name = "customer_addresses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerAddress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // QUAN HỆ NHIỀU ĐỊA CHỈ -> 1 CUSTOMER
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // TỈNH
    @ManyToOne
    @JoinColumn(name = "province_id")
    private Province province;

    // XÃ/PHƯỜNG
    @ManyToOne
    @JoinColumn(name = "ward_id")
    private Ward ward;

    @Column(name = "address_detail", length = 255)
    private String addressDetail;

    // Đánh dấu địa chỉ mặc định
    private Boolean isDefault;
}
       