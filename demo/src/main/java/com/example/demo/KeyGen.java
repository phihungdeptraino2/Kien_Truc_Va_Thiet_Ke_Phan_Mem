package com.example.demo;

import java.io.FileOutputStream;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;

public class KeyGen {
    public static void main(String[] args) throws Exception {
        // 1. Tạo cặp khóa RSA 2048 bit
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        KeyPair pair = generator.generateKeyPair();

        // 2. Lưu Public Key ra file (Để Service 1 dùng verify)
        try (FileOutputStream fos = new FileOutputStream("src/main/resources/public.pem")) {
            String pubKey = "-----BEGIN PUBLIC KEY-----\n" +
                    Base64.getMimeEncoder().encodeToString(pair.getPublic().getEncoded()) +
                    "\n-----END PUBLIC KEY-----";
            fos.write(pubKey.getBytes());
        }

        // 3. In Private Key ra màn hình (Để bạn copy làm code tạo Token)
        System.out.println("=== COPY ĐOẠN DƯỚI ĐÂY ĐỂ DÙNG TẠO TOKEN ===");
        System.out.println("-----BEGIN PRIVATE KEY-----");
        System.out.println(Base64.getMimeEncoder().encodeToString(pair.getPrivate().getEncoded()));
        System.out.println("-----END PRIVATE KEY-----");
        System.out.println("============================================");
    }
}