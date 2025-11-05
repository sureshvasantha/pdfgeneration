
package com.freelance.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.freelance.dto.InvoiceDTO;
import com.freelance.dto.PurchaseOrderDTO;

import reactor.core.publisher.Mono;

@Service
public class UpstreamClient {

    private final WebClient client;

    public UpstreamClient(WebClient upstreamWebClient) {
        this.client = upstreamWebClient;
    }

    public Mono<PurchaseOrderDTO> getPo(String id) {
        // JSON Server path: /po/{id}
        return client.get()
                .uri("/purchaseOrders/{id}", id)
                .retrieve()
                .bodyToMono(PurchaseOrderDTO.class);
    }

    public Mono<InvoiceDTO> getInvoice(String id) {
        // JSON Server path: /invoice/{id}
        return client.get()
                .uri("/invoices/{id}", id)
                .retrieve()
                .bodyToMono(InvoiceDTO.class);
    }
}
