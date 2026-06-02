package com.logistics.billing.service;

import com.logistics.billing.dto.BillingRequest;
import com.logistics.billing.dto.BillingResponse;

public interface BillingService {

    BillingResponse calculateAmount(BillingRequest request);

    BillingResponse createPayment(BillingRequest request);
}
