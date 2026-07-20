package com.venomcoding.venom_coding_api.committeemember.repository;

import com.venomcoding.venom_coding_api.committeemember.domain.CommitteeMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface CommitteeMemberRepository extends JpaRepository<CommitteeMember,Long> {

    @Query("""
      select m from CommitteeMember m
      where (m.startDate is null or m.startDate <= :asOf)
        and (m.endDate is null or m.endDate > :asOf)
    """)
    List<CommitteeMember> findActive(@Param("asOf") LocalDate asOf);

    @Query("""
      select m from CommitteeMember m
      where m.endDate is not null and m.endDate <= :asOf
    """)
    List<CommitteeMember> findEnded(@Param("asOf") LocalDate asOf);
}
