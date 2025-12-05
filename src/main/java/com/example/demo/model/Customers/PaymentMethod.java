package com.example.demo.model.Customers;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentMethod {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "payment_code",length = 50)
    private String paymentCode;

    @Column(name = "payment_name",length = 100)
    private String paymentName;

    @Column(name = "payment_image",length =100)
    private String paymentImage;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @OneToMany(mappedBy = "payment_method",cascade = CascadeType.ALL,orphanRemoval = true )
    private List<Order> orders;
}
