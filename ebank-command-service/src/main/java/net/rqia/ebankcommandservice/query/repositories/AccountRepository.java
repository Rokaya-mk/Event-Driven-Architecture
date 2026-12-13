package net.rqia.ebankcommandservice.query.repositories;

import net.rqia.ebankcommandservice.query.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<BankAccount,String> {

}
