package net.rqia.ebankcommandservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.rqia.ebankcommandservice.enums.AccountStatus;

@Getter
@AllArgsConstructor
public class ChangeAccountStatusEvent {
    private String accountId;
    private AccountStatus newStatus;

}