package net.rqia.ebankcommandservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.rqia.ebankcommandservice.enums.AccountStatus;

@Getter
@AllArgsConstructor
public class AccountCreatedEvent {
    private String accountId;
    private double initialBalance;
    private String currency;
    private AccountStatus status;
}
