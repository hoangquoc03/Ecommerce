package com.example.demo.model.Products;

import java.time.LocalDateTime;
import com.example.demo.model.Stores.ExportDetail;
import com.example.demo.model.Stores.ImportDetail;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
@Entity
@Table(name = "Products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 50)
    private String productName;
    @Column(length =50)
    private String productCode;
    @Column(length =100)
    private String productImage;
    @Column(length = 500)
    private String productDescription;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
    
    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    @OneToMany(mappedBy ="product",cascade = CascadeType.ALL)
    private List<Discount> discounts;
    @OneToMany(mappedBy ="product",cascade = CascadeType.ALL)
    private List<ProductImage> productImages;


    @OneToMany(mappedBy = "product",cascade = CascadeType.ALL)
    private List<ProductVariant> productVariants;
    @OneToMany(mappedBy = "product",cascade = CascadeType.ALL)
    private List<ExportDetail> exportDetails;
    @OneToMany(mappedBy = "product",cascade = CascadeType.ALL)
    private List<ImportDetail> importDetails;

    @OneToMany(mappedBy = "product",cascade = CascadeType.ALL)
    private List<Review> reviews;
    @OneToOne(mappedBy = "product", cascade = CascadeType.ALL)
    private ProductPost productPost;


    private Double standardPrice;
    private Double listPrice;
    private Byte discontinued;

    private Byte isFeatured;
    private Byte isNew;
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
