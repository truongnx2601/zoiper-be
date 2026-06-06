package nxt.support.zoiper_be.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import nxt.support.zoiper_be.dto.SipRequest;
import nxt.support.zoiper_be.entity.SipAccount;
import nxt.support.zoiper_be.repository.SipAccountRepository;

@RestController
@RequestMapping("/api/sip")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SipAccountController {
    
    private final SipAccountRepository sipRepository;

    @GetMapping("/{sipId}")
    public ResponseEntity<Void> handleSip(@PathVariable String sipId) {

        SipAccount sip = sipRepository.findBySipId(sipId)
                .orElseThrow(() -> new RuntimeException("Not found"));

        String zoiperUrl = buildZoiperUrl(sip);

        return ResponseEntity.status(302)
                .header("Location", zoiperUrl)
                .build();
    }

    @PostMapping("/create")
    public Map<String, String> create(@RequestBody SipRequest req) {

        Optional<SipAccount> existing =
                sipRepository.findBySipId(req.getSipId());

        if (existing.isPresent()) {

            String qrUrl =
                "https://zoiper-be.onrender.com/api/sip/" +
                existing.get().getSipId();

            return Map.of(
                "message", "already_exists",
                "qrUrl", qrUrl
            );
        }

        SipAccount sip = new SipAccount();
        sip.setSipId(req.getSipId());
        sip.setPassword(req.getPassword());
        sip.setServer(req.getServer());
        sip.setTransport(req.getTransport());

        sipRepository.save(sip);

        return Map.of(
            "message", "created",
            "qrUrl", "https://zoiper-be.onrender.com/api/sip/" + sip.getSipId()
        );
    }

    private String buildZoiperUrl(SipAccount sip) {
        return "https://oem.zoiper.com/qr.php?provider_id=6436869d37b7002bb75dbbb9ba7f6bec"
                + "&u=" + sip.getSipId()
                + "&p=" + sip.getPassword()
                + "&h=" + sip.getServer()
                + "&tr=" + sip.getTransport();
    }

}
