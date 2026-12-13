package net.rqia.ebankcommandservice.dtos;

public record DebitAccountRequestDTO(
        String accountId,
        double amount,
        String currency
) {
}
