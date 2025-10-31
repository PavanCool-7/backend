package com.example.demo.repository;

import com.example.demo.model.Site;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface SiteRepository extends JpaRepository<Site, Long> {
	List<Site> findAllByOrderByIdAsc();
	long countByStatus(String status);
}