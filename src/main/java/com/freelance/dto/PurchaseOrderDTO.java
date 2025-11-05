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
public class PurchaseOrderDTO {
	private String poNumber;
	private String clientName;
	private String clientContact;
	private String companyName;
	private String projectName;
	private LocalDate issueDate;
	private LocalDate deliveryDate;
	private String currency;
	private String paymentTerms;
	private BigDecimal subTotal;
	private BigDecimal taxAmount;
	private BigDecimal grandTotal;
	private List<PurchaseOrderItemDTO> items;
}
