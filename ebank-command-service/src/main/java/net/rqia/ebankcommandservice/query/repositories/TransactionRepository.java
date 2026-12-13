package net.rqia.ebankcommandservice.query.repositories;

import net.rqia.ebankcommandservice.query.entities.AccountTrnsaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<AccountTrnsaction,String> {
}
