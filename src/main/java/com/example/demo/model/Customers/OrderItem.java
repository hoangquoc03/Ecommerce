package com.example.demo.model.Customers;
import com.example.demo.model.Products.Product;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // thuộc order nào
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    // Sản phẩm
    @ManyToOne
    @JoinColumn(name = "product_id")
    
    private Product product;

    private Integer quantity;

    private Double price;

    @Column(name = "total_price")
    private Double totalPrice;
}
