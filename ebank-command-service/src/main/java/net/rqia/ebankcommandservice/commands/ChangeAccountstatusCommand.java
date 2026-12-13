package net.rqia.ebankcommandservice.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.rqia.ebankcommandservice.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class ChangeAccountstatusCommand {
    @TargetAggregateIdentifier
    private String accountId;
    private AccountStatus accountStatus;
}
