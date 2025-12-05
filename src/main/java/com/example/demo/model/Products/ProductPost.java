package com.example.demo.model.Products;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "product_posts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // nội dung bài đăng, mô tả chi tiết
    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(length = 200)
    private String seoTitle;

    @Column(length = 200)
    private String seoDescription;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // liên kết 1-1 với Product
    @OneToOne
    @JoinColumn(name = "product_id")
    private Product product;

}
