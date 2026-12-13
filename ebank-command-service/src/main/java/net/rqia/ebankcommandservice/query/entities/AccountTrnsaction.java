package net.rqia.ebankcommandservice.query.entities;

import jakarta.persistence.*;
import lombok.*;
import net.rqia.ebankcommandservice.query.enums.TransactionType;

import java.time.Instant;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AccountTrnsaction {
    @Id
    private String id;
    private Instant timestamp;
    private double amount;
    @Enumerated(EnumType.STRING)
    private TransactionType type;
    @ManyToOne
    private  BankAccount bankAccount;

}
