package net.rqia.ebankcommandservice.controllers;

import net.rqia.ebankcommandservice.commands.CreateAccountCommand;
import net.rqia.ebankcommandservice.dtos.CreateAccountRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/command/accounts")
public class EbankCommandController {
    private CommandGateway commandGateway;

    public EbankCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }
    @PostMapping("/create")
    public CompletableFuture<String> createAccount(CreateAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new CreateAccountCommand(
                UUID.randomUUID().toString(),
                request.initialBalance(), request.currency()
        ));
        return response;
    }

}
