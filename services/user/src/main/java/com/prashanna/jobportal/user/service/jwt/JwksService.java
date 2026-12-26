package com.prashanna.jobportal.user.service.jwt;

import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Map;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.KeyUse;
import com.nimbusds.jose.jwk.RSAKey;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JwksService {
    private final PublicKey publicKey;

    public Map<String, Object> getJwks() {
        RSAPublicKey rsaKey = (RSAPublicKey) publicKey;
        RSAKey rsakey2 = new RSAKey.Builder(rsaKey)
                .keyID("auth-key-1")
                .algorithm(JWSAlgorithm.RS256)
                .keyUse(KeyUse.SIGNATURE)
                .build().toPublicJWK();
        return new JWKSet(rsakey2).toJSONObject();

    }

}
