package com.datnguyen.erp.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "qrs")
public class QR {

    @Id
    @Column(name = "email")
    private String email;

    @Column(name = "facebookQR", nullable = true)
    private byte[] facebookQR;

    @Column(name = "instagramQR", nullable = true)
    private byte[] instagramQR;
}
