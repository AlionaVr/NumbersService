package com.example.numbers.repository;

import com.example.numbers.entity.StoredNumber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StoredNumberRepository extends JpaRepository<StoredNumber, Long> {
    List<StoredNumber> findAllByOrderByValueAsc();
}
