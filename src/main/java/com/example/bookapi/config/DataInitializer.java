package com.example.bookapi.config;

import com.example.bookapi.model.Book;
import com.example.bookapi.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedBooks(BookRepository bookRepository) {
        return args -> {
            if (bookRepository.count() == 0) {
                Book first = new Book();
                first.setTitle("Spring in Action");
                first.setAuthor("Craig Walls");
                first.setIsbn("9781617297571");
                first.setPublishedDate(LocalDate.of(2022, 3, 1));
                first.setPrice(new BigDecimal("44.99"));

                Book second = new Book();
                second.setTitle("Cloud Native Spring in Action");
                second.setAuthor("Thomas Vitale");
                second.setIsbn("9781617298424");
                second.setPublishedDate(LocalDate.of(2024, 4, 16));
                second.setPrice(new BigDecimal("49.99"));

                bookRepository.save(first);
                bookRepository.save(second);
            }
        };
    }
}
