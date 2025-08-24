package com.datnguyen.erp.Repository;

import com.datnguyen.erp.Entity.Link;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import jakarta.transaction.Transactional;
import java.util.Optional;

@Repository
public interface LinkRepositoryInterface extends JpaRepository<Link, String> {

    Optional<Link> findByEmail(String email);

    boolean existsByEmail(String email);

    @Modifying
    @Transactional
    @Query("DELETE FROM Link l WHERE l.email = :email")
    void removeLinkByEmail(@Param("email") String email);
}
