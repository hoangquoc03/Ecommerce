package com.example.demo.model.Users;
import java.time.LocalDateTime;
import java.util.Date;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import com.example.demo.model.Stores.Export;
import com.example.demo.model.Stores.Import;
import com.example.demo.model.Customers.Order;
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50)
    private String username;

    @Column(length = 50)
    private String password;

    @Column(name = "last_name", length = 20)
    private String lastName;

    @Column(name = "first_name", length = 20)
    private String firstName;

    @Column
    private Byte gender;   

    @Column(length = 50)
    private String email;

    @Column
    private Date birthday;

    @Column(length = 100)
    private String avatar;

    @Column(length = 50)
    private String code;

    @Column(length = 25)
    private String phone;

    @Column(name = "remember_token", length = 200)
    private String rememberToken;

    @Column(name = "activate_code", length = 200)
    private String activateCode;

    @Column(name = "status")
    private Byte status;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<UserRole> userRoles;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<UserPermission> userPermissions;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Import> imports;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Export> exports;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Order> orders;
}
