package net.rqia.ebankcommandservice.query.entities;

import jakarta.persistence.*;
import net.rqia.ebankcommandservice.query.enums.TransactionType;

import java.time.Instant;

@Entity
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
