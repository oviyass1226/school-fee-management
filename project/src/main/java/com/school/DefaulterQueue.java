
package com.school;

import java.util.LinkedList;
import java.util.Queue;

public class DefaulterQueue {

    private Queue<Invoice> unpaidInvoices = new LinkedList<>();

    public void addInvoice(Invoice invoice) {
        if (invoice == null) {
            throw new IllegalArgumentException(
                    "Invoice cannot be null"
            );
        }

        if (invoice.getStatus() != InvoiceStatus.PAID
                && !unpaidInvoices.contains(invoice)) {
            unpaidInvoices.offer(invoice);
        }
    }

    public Invoice getNextDefaulter() {
        return unpaidInvoices.poll();
    }

    public int getDefaulterCount() {
        return unpaidInvoices.size();
    }

    public boolean isEmpty() {
        return unpaidInvoices.isEmpty();
    }
}
