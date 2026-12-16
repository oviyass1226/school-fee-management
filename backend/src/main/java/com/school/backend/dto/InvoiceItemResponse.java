
package com.school.backend.dto;

import java.math.BigDecimal;

public class InvoiceItemResponse {

    private Integer invoiceItemId;
    private Integer feeCategoryId;
    private String categoryName;
    private BigDecimal amount;

    public InvoiceItemResponse(
            Integer invoiceItemId,
            Integer feeCategoryId,
            String categoryName,
            BigDecimal amount) {

        this.invoiceItemId = invoiceItemId;
        this.feeCategoryId = feeCategoryId;
        this.categoryName = categoryName;
        this.amount = amount;
    }

    public Integer getInvoiceItemId() {
        return invoiceItemId;
    }

    public Integer getFeeCategoryId() {
        return feeCategoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
