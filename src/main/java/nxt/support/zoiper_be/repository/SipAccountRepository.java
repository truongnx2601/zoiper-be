package nxt.support.zoiper_be.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import nxt.support.zoiper_be.entity.SipAccount;



public interface SipAccountRepository extends JpaRepository<SipAccount, Long> {
    
    Optional<SipAccount> findBySipId(String sipId);

    boolean existsBySipId(String sipId);

}
