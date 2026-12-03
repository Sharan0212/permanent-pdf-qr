package com.permanent.qr.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.springframework.stereotype.Service;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;

@Service
public class QrCodeService {
    public byte[] generateQRCode(String destination) throws WriterException, IOException {
        var matrix = new QRCodeWriter().encode(destination, BarcodeFormat.QR_CODE, 360, 360);
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(matrix, "PNG", output);
        return output.toByteArray();
    }
}
