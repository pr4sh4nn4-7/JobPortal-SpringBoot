package com.prashanna.jobportal.user.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

import com.prashanna.jobportal.user.payload.JwtProperties;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class JwtKeyConfig {

    private final JwtProperties jwtProperties;

    // @Bean
    // public PrivateKey getPrivateKey() throws IOException,
    // InvalidKeySpecException, NoSuchAlgorithmException {
    // String privateKey = new
    // String(jwtProperties.getPrivateKey().getInputStream().readAllBytes(),
    // StandardCharsets.UTF_8);
    // String encoded = privateKey
    // .replace("-----BEGIN PRIVATE KEY-----", "")
    // .replace("-----END PRIVATE KEY-----", "")
    // .replaceAll("\\s", "");
    //
    // byte[] decoded = Base64.getDecoder().decode(encoded);
    // return KeyFactory.getInstance("RSA").generatePrivate(new
    // PKCS8EncodedKeySpec(decoded));
    // }

    /*
     * @Bean
     * public PublicKey getPublicKey() throws IOException, InvalidKeySpecException,
     * NoSuchAlgorithmException {
     * 
     * String publicKey = new
     * String(jwtProperties.getPublicKey().getInputStream().readAllBytes(),
     * StandardCharsets.UTF_8);
     * 
     * String encoded = publicKey
     * .replace("-----BEGIN PUBLIC KEY-----", "")
     * .replace("-----END PUBLIC KEY-----", "")
     * .replaceAll("\\s", "");
     * 
     * byte[] decoded = Base64.getDecoder().decode(encoded);
     * return KeyFactory.getInstance("RSA").generatePublic(new
     * X509EncodedKeySpec(decoded));
     * 
     * }
     */

    @Bean
    public RSAPrivateKey rsaPrivateKey() throws IOException, GeneralSecurityException {
        byte[] decoded = readPem(jwtProperties.getPrivateKey(), "PRIVATE KEY");
        return (RSAPrivateKey) KeyFactory.getInstance("RSA")
                .generatePrivate(new PKCS8EncodedKeySpec(decoded));
    }

    @Bean
    public RSAPublicKey rsaPublicKey() throws IOException, GeneralSecurityException {
        byte[] decoded = readPem(jwtProperties.getPublicKey(), "PUBLIC KEY");
        return (RSAPublicKey) KeyFactory.getInstance("RSA")
                .generatePublic(new X509EncodedKeySpec(decoded));
    }

    private byte[] readPem(Resource resource, String type) throws IOException {
        try (InputStream in = resource.getInputStream()) {
            String encoded = new String(in.readAllBytes(), StandardCharsets.UTF_8)
                    .replace("-----BEGIN " + type + "-----", "")
                    .replace("-----END " + type + "-----", "")
                    .replaceAll("\\s", "");
            return Base64.getDecoder().decode(encoded);
        }
    }

}
