package com.post_hub.iam_service.security.encrypt;

import org.hibernate.engine.transaction.jta.platform.internal.SynchronizationRegistryBasedSynchronizationStrategy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHasher {
    public static void main(String[] args) {

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String first_password =  encoder.encode("Test1111111111!");
        String second_password =  encoder.encode("Teadsadsdasd11!");
        String third_password =  encoder.encode("asdaredsa2111!");
        System.out.println("Hashed Password: " + first_password);
        System.out.println("Hashed Password: " + second_password);
        System.out.println("Hashed Password: " + third_password);
    }
}
