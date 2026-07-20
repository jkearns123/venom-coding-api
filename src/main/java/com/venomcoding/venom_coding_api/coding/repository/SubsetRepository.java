package com.venomcoding.venom_coding_api.coding.repository;

import com.venomcoding.venom_coding_api.coding.domain.model.Subset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubsetRepository extends JpaRepository<Subset,Long> {
    Optional<Subset> findByName(String name);
    List<Subset> findAllByOrderByNameAsc();
}
