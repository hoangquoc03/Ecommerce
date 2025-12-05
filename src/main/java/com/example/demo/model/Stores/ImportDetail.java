package com.example.demo.model.Stores;
import java.time.LocalDateTime;

import com.example.demo.model.Products.Product;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
@Entity
@Table(name = "import_details")
@Data   
@NoArgsConstructor
@AllArgsConstructor

public class ImportDetail {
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
    @JoinColumn(name = "import_id")
    private Import imports;

    @OneToMany(mappedBy = "importDetails", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExportDetail> exportDetails;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
}
