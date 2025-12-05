package com.example.demo.model.Customers;
import com.example.demo.model.Products.Product;
import com.example.demo.model.Products.Review;
import com.example.demo.model.Vouchers.CustomerVoucher;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.time.LocalDateTime;
import java.util.Date;
@Entity
@Table(name = "customers")
@Data   
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50)
    private String username;

    @Column(length = 50)
    private String password;

    @Column(name = "last_name", length = 20)
    private String lastName;

    @Column(name = "first_name", length = 20)
    private String firstName;

    @Column
    private Byte gender;   

    @Column(length = 50)
    private String email;

    @Column
    private Date birthday;

    @Column(length = 100)
    private String avatar;

    @Column(length = 50)
    private String code;

    @Column(length = 25)
    private String phone;
    // địa chỉ
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CustomerAddress> addresses;
    // danh sách yêu thích
    @ManyToMany
    @JoinTable(
            name = "customer_wishlist",
            joinColumns = @JoinColumn(name = "customer_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private List<Product> wishlist;
    // giỏ hàng
    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL)
    private Cart cart;
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> CartItems;
//đơn hàng
    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Order> orders;
// đánh giá
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Review> reviews;
    // voucher
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CustomerVoucher> customerVouchers;

    @Column(name = "remember_token", length = 200)
    private String rememberToken;

    @Column(name = "activate_code", length = 200)
    private String activateCode;

    @Column(name = "status")
    private Byte status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}
