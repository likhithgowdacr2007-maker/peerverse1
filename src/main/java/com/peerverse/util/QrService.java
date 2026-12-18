package com.peerverse.util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/**
 * Generates PNG QR codes in pure Java using Google ZXing.
 */
public final class QrService {
    private QrService() {}

    public static byte[] generatePng(String text, int size) throws WriterException, IOException {
        String content = (text == null || text.isBlank()) ? "https://localhost:8080" : text.trim();
        int boundedSize = Math.max(120, Math.min(512, size));
        QRCodeWriter writer = new QRCodeWriter();
        BitMatrix matrix = writer.encode(content, BarcodeFormat.QR_CODE, boundedSize, boundedSize);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(matrix, "PNG", out);
        return out.toByteArray();
    }
}
