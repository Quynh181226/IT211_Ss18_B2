package com.session18_bai2.config;

import com.session18_bai2.entity.Product;
import com.session18_bai2.entity.User;
import com.session18_bai2.repository.ProductRepository;
import com.session18_bai2.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, ProductRepository productRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            userRepository.save(new User(null, "admin", passwordEncoder.encode("admin123"), "ADMIN"));
            userRepository.save(new User(null, "staff", passwordEncoder.encode("staff123"), "STAFF"));
            userRepository.save(new User(null, "customer", passwordEncoder.encode("customer123"), "CUSTOMER"));
        }

        if (productRepository.count() == 0) {
            productRepository.save(new Product(null, "Tra sua truyen thong", "Tra sua huong vi truyen thong thom ngon", new BigDecimal("35000"), "M", "Tran chau den"));
            productRepository.save(new Product(null, "Tra sua thai xanh", "Tra thai xanh thanh mat", new BigDecimal("38000"), "L", "Thach trai cay"));
            productRepository.save(new Product(null, "Tra sua tran chau duong den", "Su ket hop hoan hao giua sua tuoi va duong den", new BigDecimal("45000"), "M", "Tran chau duong den"));
        }
    }
}
