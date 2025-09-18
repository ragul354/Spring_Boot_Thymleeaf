package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface Repository extends JpaRepository<Data, String> {
	@Query(value = "select max(to_number(id)) from doop",nativeQuery = true)
	Long findMaxId();
}
