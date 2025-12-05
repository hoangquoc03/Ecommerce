package com.example.demo.model.Stores;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
@Entity
@Table(name = "stores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Store {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name ="store_name",length =100)
    private String StoreName;
    @Column(name ="store_code",length = 100)
    private String StoreCode;
    @Column(name ="store_description",length = 500)
    private String StoreDescription;
    @Column(name ="store_image",length = 100)
    private String StoreImage;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "store",cascade =  CascadeType.ALL)
    private List<Export> exports;
    @OneToMany(mappedBy = "store",cascade =  CascadeType.ALL)
    private List<Import> imports;
}
