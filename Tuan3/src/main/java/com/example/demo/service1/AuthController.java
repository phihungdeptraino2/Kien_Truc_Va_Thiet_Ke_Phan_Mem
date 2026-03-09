package com.example.demo.service1;

import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.KeyFactory;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.Date;

@RestController
public class AuthController {

    // DÁN PRIVATE KEY BẠN VỪA COPY VÀO GIỮA DẤU NGOẶC KÉP DƯỚI ĐÂY
    // (Nhớ là một chuỗi dài, không được xuống dòng trong String java, hoặc dùng Text Block """ """)
    private String PRIVATE_KEY_STRING = """
            -----BEGIN PUBLIC KEY-----
            MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAwk/XaiUtltjhQ86B25srAMCTCqORE44+
            4+DaE84GgD4PXOdpCVXlxzaD5lZU0BOLhb3ZeB2R6H+05+sBiClMsWwLr40BQq+yS9GO59y1rRJz
            HyxOKOzDi6mVUrxz2EEwdxlOqd5paB/oubfZ3Jt5nPPqBpilFLazAIGMFy10bnQJgZXddPiADB1T
            2RMGsHuOjE5yHOSuAwNXBl+9SDbuyATKBA9Dds+OQeoURIi1ahFAYWZlJdNnL0LC6+W+55K/Fhue
            SEAteKZ+D6oc4Kk+ndTTIZMFGfV+u20ZKMs5gZv0vf6pTuoqp66kedJ52KGKpYaP9RuPHN1AkL5A
            QKAefQIDAQAB
            -----END PUBLIC KEY-----
            """;

    @PostMapping("/auth/login")
    public String login() throws Exception {
        // 1. Chuyển chuỗi String thành đối tượng Private Key thật
        String key = PRIVATE_KEY_STRING
                .replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s", "");
        byte[] keyBytes = Base64.getDecoder().decode(key);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory kf = KeyFactory.getInstance("RSA");
        RSAPrivateKey privateKey = (RSAPrivateKey) kf.generatePrivate(spec);

        // 2. Tạo nội dung Token (Payload)
        JWTClaimsSet claims = new JWTClaimsSet.Builder()
                .subject("User_Test_RabbitMQ")
                .expirationTime(new Date(new Date().getTime() + 1000 * 60 * 60)) // Hết hạn sau 1 tiếng
                .build();

        // 3. Ký tên vào Token bằng thuật toán RSA
        SignedJWT signedJWT = new SignedJWT(
                new JWSHeader(JWSAlgorithm.RS256),
                claims
        );
        signedJWT.sign(new RSASSASigner(privateKey));

        // 4. Trả về Token
        return signedJWT.serialize();
    }
}