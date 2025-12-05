package com.example.demo.model.Stores;
import java.time.LocalDateTime;
import com.example.demo.model.Users.User;
import com.example.demo.model.Customers.Order;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
@Entity
@Table(name = "exports")
@Data   
@NoArgsConstructor
@AllArgsConstructor
public class Export {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "export_date")
    private LocalDateTime exportDate;
    @Column(name = "export_description",length = 200)
    private String exportDescription;
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
    @ManyToOne
    @JoinColumn(name = "store_id")
    private Store store;
    @OneToMany(mappedBy = "export", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExportDetail> exportDetails;
}

