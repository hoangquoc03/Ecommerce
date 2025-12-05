package com.example.demo.model.Stores;
import java.time.LocalDateTime;

import com.example.demo.model.Products.Product;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "export_details")
@Data   
@NoArgsConstructor
@AllArgsConstructor
public class ExportDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name ="quantity_exported")
    private Integer quantityExported;
    @Column(name ="unit_price")
    private Double unitPrice;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "export_id")
    private Export export;

    @ManyToOne
    @JoinColumn(name = "import_detail_id")
    private ImportDetail importDetail;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
}
