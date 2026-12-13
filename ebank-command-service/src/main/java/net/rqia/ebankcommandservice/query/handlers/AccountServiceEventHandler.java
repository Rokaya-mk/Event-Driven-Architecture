package net.rqia.ebankcommandservice.query.handlers;

import net.rqia.ebankcommandservice.events.AccountCreatedEvent;
import net.rqia.ebankcommandservice.events.AccountCreditedEvent;
import net.rqia.ebankcommandservice.events.AccountDebitedEvent;
import net.rqia.ebankcommandservice.events.ChangeAccountStatusEvent;
import net.rqia.ebankcommandservice.query.entities.AccountTrnsaction;
import net.rqia.ebankcommandservice.query.entities.BankAccount;
import net.rqia.ebankcommandservice.query.enums.TransactionType;
import net.rqia.ebankcommandservice.query.repositories.AccountRepository;
import net.rqia.ebankcommandservice.query.repositories.TransactionRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AccountServiceEventHandler {

    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;

    public AccountServiceEventHandler(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @EventHandler
    public void on (AccountCreatedEvent event, EventMessage eventMessage){
        BankAccount bankAccount = BankAccount.builder()
                .accountId(event.getAccountId())
                .balance(event.getInitialBalance())
                .createdAt(eventMessage.getTimestamp())
                .status(event.getStatus())
                .currency(event.getCurrency())
                .build();
        accountRepository.save(bankAccount);
    }

    public void on (AccountCreditedEvent event, EventMessage eventMessage){
        BankAccount bankAccount = accountRepository.findById(event.getAccountId()).get();
        bankAccount.setBalance(bankAccount.getBalance() + event.getAmount());
        BankAccount savedAccount = accountRepository.save(bankAccount);
        AccountTrnsaction accountTrnsaction = AccountTrnsaction.builder()
                .id(eventMessage.getIdentifier())
                .amount(event.getAmount())
                .type(TransactionType.CREDIT)
                .bankAccount(savedAccount)
                .timestamp(eventMessage.getTimestamp())
                .build();
        transactionRepository.save(accountTrnsaction);

    }

    @EventHandler
    public void on (AccountDebitedEvent event, EventMessage eventMessage){
        BankAccount bankAccount = accountRepository.findById(event.getAccountId()).get();
        bankAccount.setBalance(bankAccount.getBalance() - event.getAmount());
        BankAccount savedAccount = accountRepository.save(bankAccount);
        AccountTrnsaction accountTrnsaction = AccountTrnsaction.builder()
                .id(eventMessage.getIdentifier())
                .amount(event.getAmount())
                .type(TransactionType.DEBIT)
                .bankAccount(savedAccount)
                .timestamp(eventMessage.getTimestamp())
                .build();
        transactionRepository.save(accountTrnsaction);

    }

    @EventHandler
    public void on (ChangeAccountStatusEvent event, EventMessage eventMessage){
        BankAccount bankAccount = accountRepository.findById(event.getAccountId()).get();
        bankAccount.setStatus(event.getNewStatus());
        accountRepository.save(bankAccount);
    }
}
