package com.example.demo.model.Vouchers;
import com.example.demo.model.Products.Product;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_roles")
@Data    
@NoArgsConstructor
@AllArgsConstructor
public class ProductVoucher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name ="product_id")
    private Product product;
    
    @ManyToOne 
    @JoinColumn(name ="voucher_id")
    private Voucher voucher;
}
