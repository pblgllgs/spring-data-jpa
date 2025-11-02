package com.pblgllgs.baseentity;

import com.pblgllgs.baseentity.entity.Product;
import com.pblgllgs.baseentity.entity.User;
import com.pblgllgs.baseentity.repository.AuthorityRepository;
import com.pblgllgs.baseentity.repository.ProductRepository;
import com.pblgllgs.baseentity.repository.RoleRepository;
import com.pblgllgs.baseentity.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class Runner implements CommandLineRunner {
    private final ProductRepository productRepository;
    private final AuthorityRepository authorityRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.findById(1L).isEmpty()) {
            Product product = new Product();
            product.setId(1L);
            product.setName("PC");
            product.setPrice(25.0);
            product.setCreatedBy("pblgllgs");
            product.setLastModifiedBy("never");
            product.setCreatedDate(LocalDateTime.now());
            productRepository.save(product);
        }
        if (userRepository.findById(1L).isEmpty()) {
            User user = new User(
                    1L, "user", "12345", "user@gmail.com"
            );
        }
    }
}
