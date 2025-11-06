package com.example.gateway;

import com.example.gateway.entity.Product;
import com.example.gateway.entity.User;
import com.example.gateway.repository.ProductRepository;
import com.example.gateway.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(UserRepository userRepository, ProductRepository productRepository) {
        return args -> {
            // 초기 사용자 데이터
            User user1 = User.builder()
                    .username("user1")
                    .password("password1")
                    .name("홍길동")
                    .email("user1@example.com")
                    .build();

            User user2 = User.builder()
                    .username("user2")
                    .password("password2")
                    .name("김철수")
                    .email("user2@example.com")
                    .build();

            userRepository.save(user1);
            userRepository.save(user2);

            // 초기 상품 데이터
            Product product1 = Product.builder()
                    .name("노트북")
                    .description("고성능 노트북")
                    .price(new BigDecimal("1500000"))
                    .stock(10)
                    .build();

            Product product2 = Product.builder()
                    .name("스마트폰")
                    .description("최신 스마트폰")
                    .price(new BigDecimal("1000000"))
                    .stock(20)
                    .build();

            productRepository.save(product1);
            productRepository.save(product2);
        };
    }
} 