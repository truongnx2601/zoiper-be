package nxt.support.zoiper_be.service;

import org.springframework.stereotype.Service;

import nxt.support.zoiper_be.entity.SipAccount;
import nxt.support.zoiper_be.repository.SipAccountRepository;

@Service
public class SipAccountService {
    
    private SipAccountRepository sipAccountRepository;

    public SipAccountService(SipAccountRepository sipAccountRepository) {
        this.sipAccountRepository = sipAccountRepository;
    }

    public SipAccount Create(SipAccount sipAccount) {
        return sipAccountRepository.save(sipAccount);
    }

}
