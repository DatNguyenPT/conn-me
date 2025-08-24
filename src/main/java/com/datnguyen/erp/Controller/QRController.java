package com.datnguyen.erp.Controller;

import com.datnguyen.erp.DTO.CreateQR;
import com.datnguyen.erp.DTO.DecodeQR;
import com.datnguyen.erp.Entity.QR;
import com.datnguyen.erp.Service.QRService;
import com.google.zxing.WriterException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/qr")
@AllArgsConstructor
public class QRController {
    private final QRService qrService;

    @PostMapping("/generate")
    public ResponseEntity<String> create(@Valid @RequestBody CreateQR createQR) {
        try {
            boolean success = qrService.saveQR(createQR);
            if (success) {
                return ResponseEntity.ok("QR generated successfully");
            } else {
                return ResponseEntity.badRequest().body("Cannot generate QR - User not found or invalid type");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error generating QR: " + e.getMessage());
        }
    }

    @PostMapping("/decode")
    public ResponseEntity<String> decode(@Valid @RequestBody DecodeQR decodeQR) {
        try {
            Optional<QR> qrOpt = qrService.getQRByEmail(decodeQR.getEmail());

            if(qrOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("QR not found for email: " + decodeQR.getEmail());
            }

            QR qr = qrOpt.get();
            byte[] bytes = null;
            String lowerType = decodeQR.getType().toLowerCase();

            if("facebook".equals(lowerType)) {
                bytes = qr.getFacebookQR();
            } else if("instagram".equals(lowerType)) {
                bytes = qr.getInstagramQR();
            } else {
                return ResponseEntity.badRequest().body("Invalid type. Use 'facebook' or 'instagram'");
            }

            if(bytes != null) {
                String base64QR = qrService.decodeBitMatrixToBase64(bytes);
                return ResponseEntity.ok(base64QR);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No QR found for type: " + decodeQR.getType());
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error decoding QR: " + e.getMessage());
        }
    }
}