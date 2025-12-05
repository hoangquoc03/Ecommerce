package com.example.demo.model.Users;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_roles")
@Data   
@NoArgsConstructor
@AllArgsConstructor
public class UserPermission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name ="permission_id")
    private Permission permission;
    @ManyToOne 
    @JoinColumn(name ="role_id")
    private Role role;
}
