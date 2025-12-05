package com.example.demo.model.Vouchers;
import com.example.demo.model.Customers.Customer;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_roles")
@Data   
@NoArgsConstructor
@AllArgsConstructor
public class CustomerVoucher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name ="customer_id")
    private Customer customer;
    @ManyToOne 
    @JoinColumn(name ="voucher_id")
    private Voucher voucher;
}
