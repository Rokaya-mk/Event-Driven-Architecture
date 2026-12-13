package net.rqia.ebankcommandservice.dtos;

import net.rqia.ebankcommandservice.enums.AccountStatus;

public record ChangeAccountStatusRequestDTO(
        AccountStatus accountStatus
) {
}
