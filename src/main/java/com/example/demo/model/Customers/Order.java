package com.example.demo.model.Customers;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.*;
import lombok.*;
import com.example.demo.model.Users.User;
@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // Thuộc về khách nào
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // Tổng tiền toàn đơn
    private Double totalPrice;

    // Phương thức thanh toán
    @ManyToOne
    @JoinColumn(name ="payment_method_id")
    private PaymentMethod paymentMethod;
    @ManyToOne
    @JoinColumn(name ="user_id")
    private User user;

    private LocalDateTime createdAt;

    // Danh sách sản phẩm trong đơn
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;
}
