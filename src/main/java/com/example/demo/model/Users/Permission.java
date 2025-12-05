package com.example.demo.model.Users;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;
@Entity
@Table(name = "permissions")
@Data   
@NoArgsConstructor
@AllArgsConstructor
public class Permission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name ="permission_name",length = 50)
    private String permissionName;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

   @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<UserPermission> userPermissions;

    @OneToMany(mappedBy = "permission",cascade = CascadeType.ALL)
    private List<RolePermission> rolePermissions;
}
