package net.rqia.ebankcommandservice.controllers;

import net.rqia.ebankcommandservice.commands.ChangeAccountstatusCommand;
import net.rqia.ebankcommandservice.commands.CreateAccountCommand;
import net.rqia.ebankcommandservice.commands.CreditAccountCommand;
import net.rqia.ebankcommandservice.commands.DebitAccountCommand;
import net.rqia.ebankcommandservice.dtos.ChangeAccountStatusRequestDTO;
import net.rqia.ebankcommandservice.dtos.CreateAccountRequestDTO;
import net.rqia.ebankcommandservice.dtos.CreditAccountRequestDTO;
import net.rqia.ebankcommandservice.dtos.DebitAccountRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
@RequestMapping("/command/accounts")
public class EbankCommandController {
    private CommandGateway commandGateway;
    private EventStore eventStore;

    public EbankCommandController(CommandGateway commandGateway, EventStore eventStore) {
        this.commandGateway = commandGateway;
        this.eventStore = eventStore;
    }
    @PostMapping("/create")
    public CompletableFuture<String> createAccount(CreateAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new CreateAccountCommand(
                UUID.randomUUID().toString(),
                request.initialBalance(), request.currency()
        ));
        return response;
    }

    @PostMapping("/credit")
    public CompletableFuture<String> creditAccount(CreditAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(
                new CreditAccountCommand(
                        request.accountId(),
                        request.amount(),
                        request.currency()
        ));
        return response;
    }

    @PostMapping("/debit")
    public CompletableFuture<String> debitAccount(DebitAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(
                new DebitAccountCommand(
                        request.accountId(),
                        request.amount(),
                        request.currency()
                ));
        return response;
    }

    @PostMapping("/changeStatus")
    public CompletableFuture<String> changeStatusAccount(ChangeAccountStatusRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(
                new ChangeAccountstatusCommand(
                        request.accountId(),
                        request.accountStatus()
                ));
        return response;
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String exceptionHandler(Exception e){
        return e.getMessage();
    }

    @GetMapping("/eventStore/{accountId}")
    public Stream eventStore(@PathVariable String accountId){
        return eventStore.readEvents(accountId).asStream() ;
    }

}
