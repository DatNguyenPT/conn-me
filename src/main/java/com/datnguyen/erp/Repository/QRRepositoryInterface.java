package com.datnguyen.erp.Repository;

import com.datnguyen.erp.Entity.QR;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QRRepositoryInterface extends JpaRepository<QR, String> { // Changed from Integer to String
    Optional<QR> findByEmail(String email);

    @Modifying
    @Transactional
    @Query("UPDATE QR qr SET qr.facebookQR = :facebookQR WHERE qr.email = :email")
    int updateFBQR(@Param("email") String email, @Param("facebookQR") byte[] facebookQR); // Fixed return type and added @Param

    @Modifying
    @Transactional
    @Query("UPDATE QR qr SET qr.instagramQR = :instagramQR WHERE qr.email = :email")
    int updateInstagramQR(@Param("email") String email, @Param("instagramQR") byte[] instagramQR);

    @Modifying
    @Transactional
    @Query("DELETE FROM QR qr WHERE qr.email = :email")
    void removeQRByEmail(@Param("email") String email);
}