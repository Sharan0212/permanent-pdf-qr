package com.permanent.qr.controller;

import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.google.zxing.WriterException;
import com.permanent.qr.service.QrCodeService;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class PdfQrController {
    private final QrCodeService qrCodeService;
    public PdfQrController(QrCodeService qrCodeService) { this.qrCodeService = qrCodeService; }

    @GetMapping(value = "/api/qr/menu.png", produces = MediaType.IMAGE_PNG_VALUE)
    @ResponseBody
    public byte[] currentQr(HttpServletRequest request) throws WriterException, IOException {
        return qrCodeService.generateQRCode(publicBaseUrl(request) + "/welcome");
    }

    @GetMapping(value = "/api/qr/menu.png", params = "download")
    @ResponseBody
    public org.springframework.http.ResponseEntity<byte[]> downloadQr(@RequestParam(name = "download", required = false) String download, HttpServletRequest request) throws WriterException, IOException {
        byte[] qr = qrCodeService.generateQRCode(publicBaseUrl(request) + "/welcome");
        return org.springframework.http.ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"le-curry-royal-menu-qr.png\"")
                .contentType(MediaType.IMAGE_PNG).body(qr);
    }

    private String publicBaseUrl(HttpServletRequest request) {
        String configured = System.getenv("APP_PUBLIC_BASE_URL");
        if (configured != null && !configured.isBlank()) return configured.replaceAll("/$", "");
        String forwardedProto = request.getHeader("X-Forwarded-Proto");
        String scheme = forwardedProto == null ? request.getScheme() : forwardedProto.split(",")[0].trim();
        String forwardedHost = request.getHeader("X-Forwarded-Host");
        String host = forwardedHost == null ? request.getHeader("Host") : forwardedHost.split(",")[0].trim();
        if (host == null || host.isBlank()) host = request.getServerName() + ":" + request.getServerPort();
        return scheme + "://" + host;
    }
}
