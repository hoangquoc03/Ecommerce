package com.example.demo.model.Users;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_roles")
@Data   
@NoArgsConstructor
@AllArgsConstructor
public class UserRole {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name ="user_id")
    private User user;
    @ManyToOne 
    @JoinColumn(name ="role_id")
    private Role role;
}
