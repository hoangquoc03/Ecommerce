package com.example.demo.model.Vouchers;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
@Entity
@Table(name = "vouchers")
@Data   
@NoArgsConstructor
@AllArgsConstructor
public class Voucher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name ="voucher_name",length = 50)
    private String voucherName;
    @Column(name ="voucher_code",length = 50)
    private String voucherCode;

    @Column(name ="voucher_description",length = 50)
    private String voucherDescription;

    private Double discountPercent;
    private Double discountAmount;

    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private Integer usageLimit;     

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at") 
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "voucher", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ProductVoucher> productVouchers;
    @OneToMany(mappedBy = "voucher", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CustomerVoucher> customerVouchers;
}
