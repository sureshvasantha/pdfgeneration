package com.freelance.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InvoiceDTO {
        private String invoiceNumber;
        private String poNumber;
        private String clientName;
        private String companyName;
        private LocalDate invoiceDate;
        private LocalDate dueDate;
        private String currency;
        private BigDecimal subTotal;
        private BigDecimal taxAmount;
        private BigDecimal grandTotal;
        private BigDecimal amountPaid;
        private BigDecimal balanceDue;
        private List<InvoiceItemDTO> items;
}
