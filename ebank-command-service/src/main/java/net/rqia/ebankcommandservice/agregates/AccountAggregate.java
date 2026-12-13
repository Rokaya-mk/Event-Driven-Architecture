package net.rqia.ebankcommandservice.agregates;

import lombok.extern.slf4j.Slf4j;
import net.rqia.ebankcommandservice.commands.CreateAccountCommand;
import net.rqia.ebankcommandservice.commands.CreditAccountCommand;
import net.rqia.ebankcommandservice.enums.AccountStatus;
import net.rqia.ebankcommandservice.events.AccountCreatedEvent;
import net.rqia.ebankcommandservice.events.AccountCreditedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String accountId;
    private double balance;
    private String currency;
    private AccountStatus status;

    public AccountAggregate(){}

    @CommandHandler
    public AccountAggregate(CreateAccountCommand command){
        log.info("*** CreateAccountCommand Received *** ");
        if (command.getInitialBalance()<=0) throw new RuntimeException("Initial balance must be positive");
        AggregateLifecycle.apply(new AccountCreatedEvent(
                command.getAccountId(),
                command.getInitialBalance(),
                command.getCurrency(),
                AccountStatus.ACTIVATED
        ));
    }

    @CommandHandler
    public void handle(CreditAccountCommand command){
        log.info("*** CreditAccountCommand Received ***");
        if (command.getAmount()<=0) throw new RuntimeException("Initial balance must be positive");
        if(!this.status.equals(AccountStatus.ACTIVATED)) throw new RuntimeException("Account not activated");
        AggregateLifecycle.apply(new AccountCreditedEvent(
                command.getAccountId(),
                command.getAmount(),
                command.getCurrency()
        ));
    }
    @EventSourcingHandler
    public void on(AccountCreatedEvent event){
        log.info("=== AccountCreatedEvent Occured === ");
        this.accountId = event.getAccountId();
        this.balance = event.getInitialBalance();
        this.currency = event.getCurrency();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(AccountCreditedEvent event){
        log.info("=== AccountCreditedEvent Occured === ");
        this.accountId = event.getAccountId();
        this.balance = this.balance + event.getAmount() ;
    }
}
