package com.example.numbers.repository;

import com.example.numbers.entity.StoredNumber;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ExtendWith(SpringExtension.class)
@Testcontainers
class StoredNumberRepositoryIT {

    @Container
    static final PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:15-alpine")
                    .withDatabaseName("numbersdb")
                    .withUsername("numbers")
                    .withPassword("numbers");

    @DynamicPropertySource
    static void configure(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "create-drop");
    }

    @Autowired
    private StoredNumberRepository repository;

    @Test
    void findAllByOrderByValueAsc_shouldReturnNumbersSortedAscending() {
        StoredNumber three = new StoredNumber();
        three.setValue(3);
        repository.save(three);

        StoredNumber one = new StoredNumber();
        one.setValue(1);
        repository.save(one);

        StoredNumber two = new StoredNumber();
        two.setValue(2);
        repository.save(two);

        List<StoredNumber> result = repository.findAllByOrderByValueAsc();

        assertThat(result)
                .extracting(StoredNumber::getValue)
                .containsExactly(1, 2, 3);
    }
}
