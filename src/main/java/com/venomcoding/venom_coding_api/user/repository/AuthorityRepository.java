package com.venomcoding.venom_coding_api.user.repository;

import com.venomcoding.venom_coding_api.user.domain.Authority;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorityRepository extends JpaRepository<Authority, String> {
}
