package com.datnguyen.erp.Service;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Optional;

import com.datnguyen.erp.DTO.CreateQR;
import com.datnguyen.erp.Entity.QR;
import com.datnguyen.erp.Repository.LinkRepositoryInterface;
import com.datnguyen.erp.Repository.QRRepositoryInterface;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class QRService {
    private final QRRepositoryInterface qrRepositoryInterface;
    private final LinkRepositoryInterface linkRepositoryInterface;

    public Optional<QR> getQRByEmail(String email) {
        try{
            return qrRepositoryInterface.findByEmail(email);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public BitMatrix createQR(CreateQR createQR) throws WriterException, IOException  {
        String data = createQR.getUrl();
        String charset = createQR.getCharset();
        int height = createQR.getHeight();
        int width = createQR.getWidth();

        BitMatrix matrix = new MultiFormatWriter().encode(
                new String(data.getBytes(charset), charset),
                BarcodeFormat.QR_CODE, width, height);

        return matrix;
    }

    public byte[] encodeBitMatrixToByteArray (BitMatrix bitMatrix) throws WriterException, IOException {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", stream);
        return stream.toByteArray();
    }

    public String decodeBitMatrixToBase64 (byte[] qrBytes) throws WriterException, IOException {
        String base64 = Base64.getEncoder().encodeToString(qrBytes);
        return "data:image/png;base64," + base64;
    }

    public boolean saveQR(CreateQR createQR) throws WriterException, IOException {
        BitMatrix bitMatrix = createQR(createQR);
        byte[] qrBytes = encodeBitMatrixToByteArray(bitMatrix);
        boolean userExisted = linkRepositoryInterface.existsByEmail(createQR.getEmail());

        if(userExisted) {
            Optional<QR> existingQR = qrRepositoryInterface.findByEmail(createQR.getEmail());
            String type = createQR.getType().toLowerCase(); // Convert to lowercase for comparison

            QR qr;
            if(existingQR.isPresent()) {
                qr = existingQR.get();
            } else {
                // Create new QR entity if doesn't exist
                qr = new QR();
                qr.setEmail(createQR.getEmail());
            }

            if("facebook".equals(type)) { // Use .equals() instead of ==
                qr.setFacebookQR(qrBytes);
            } else if ("instagram".equals(type)) {
                qr.setInstagramQR(qrBytes);
            } else {
                return false; // Invalid type
            }

            try{
                qrRepositoryInterface.save(qr); // Use save() instead of custom update
                return true;
            } catch(Exception e){
                throw new RuntimeException("Failed to save QR: " + e.getMessage());
            }
        }
        return false;
    }
}
