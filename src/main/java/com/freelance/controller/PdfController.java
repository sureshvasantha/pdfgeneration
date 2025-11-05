package com.freelance.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.freelance.dto.InvoiceDTO;
import com.freelance.dto.PurchaseOrderDTO;
import com.freelance.service.PdfService;
import com.freelance.service.UpstreamClient;

import java.util.Map;

@RestController
@RequestMapping("/pdf")
public class PdfController {

    private final UpstreamClient upstream;
    private final PdfService pdf;

    public PdfController(UpstreamClient upstream, PdfService pdf) {
        this.upstream = upstream;
        this.pdf = pdf;
    }

    @GetMapping("/po/{id}")
    public ResponseEntity<byte[]> generatePo(@PathVariable String id) {
        PurchaseOrderDTO po = upstream.getPo(id).block();
        byte[] bytes = pdf.render("po", Map.of("po", po));
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=PO-" + po.getPoNumber() + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(bytes);
    }

    @GetMapping("/invoice/{id}")
    public ResponseEntity<byte[]> generateInvoice(@PathVariable String id) {
        InvoiceDTO inv = upstream.getInvoice(id).block();
        byte[] bytes = pdf.render("invoice", Map.of("invoice", inv));
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=INV-" + inv.getInvoiceNumber() + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(bytes);
    }
}
