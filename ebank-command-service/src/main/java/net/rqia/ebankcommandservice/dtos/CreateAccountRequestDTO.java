package net.rqia.ebankcommandservice.dtos;

public record CreateAccountRequestDTO(
        double initialBalance, String currency
) {
}
