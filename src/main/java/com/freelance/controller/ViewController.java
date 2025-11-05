package com.freelance.controller;

import com.freelance.dto.InvoiceDTO;
import com.freelance.dto.PurchaseOrderDTO;
import com.freelance.service.UpstreamClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import reactor.core.publisher.Mono;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/view")
public class ViewController {

    private final UpstreamClient upstreamClient;

    @GetMapping("/invoice/{id}")
    public String viewInvoice(@PathVariable String id, Model model) {
        log.info("Rendering Invoice view for id: {}", id);
        Mono<InvoiceDTO> invoiceMono = upstreamClient.getInvoice(id);
        InvoiceDTO invoice = invoiceMono.block();
        model.addAttribute("invoice", invoice);
        return "invoice"; // corresponds to src/main/resources/templates/invoice.html
    }

    @GetMapping("/po/{id}")
    public String viewPo(@PathVariable String id, Model model) {
        log.info("Rendering PO view for id: {}", id);
        Mono<PurchaseOrderDTO> poMono = upstreamClient.getPo(id);
        PurchaseOrderDTO po = poMono.block(); // only for synchronous rendering (browser view)
        model.addAttribute("po", po);
        return "po"; // this corresponds to src/main/resources/templates/po.html
    }
}
