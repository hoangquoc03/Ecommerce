package com.example.demo.model.Stores;
import java.time.LocalDateTime;
import com.example.demo.model.Users.User;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;
@Entity
@Table(name = "imports")
@Data   
@NoArgsConstructor
@AllArgsConstructor
public class Import {
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "import_date")
    private LocalDateTime importDate;
    @Column(name = "import_description",length = 200)
    private String importDescription;
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    
    @ManyToOne
    @JoinColumn(name = "store_id")
    private Store store;

    @OneToMany(mappedBy = "import", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ImportDetail> importDetails;
}
