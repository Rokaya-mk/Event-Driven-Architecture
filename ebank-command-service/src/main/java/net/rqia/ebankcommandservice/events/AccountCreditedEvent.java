package net.rqia.ebankcommandservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.rqia.ebankcommandservice.enums.AccountStatus;

@Getter
@AllArgsConstructor
public class AccountCreditedEvent {
    private String accountId;
    private double amount;
    private String currency;
}
