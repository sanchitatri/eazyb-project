package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.CustomerDetailsDto;

public interface ICustomerService {
    /**
     *
     * @param mobileNumber
     * @return Customer Details based on mobileNumber
     */
    CustomerDetailsDto fetchCustomerDetails(String mobileNumber,String correlationId);
}
