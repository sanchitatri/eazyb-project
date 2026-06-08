package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.CustomerDto;

public interface IAccountsService {
    /**
     * This method is used to create a new account for a customer.
     * @param customerDto
     */
    void createAccount(CustomerDto customerDto);

    /**
     *
     * @param mobileNumber
     * @return Accounts Details based on mobileNumber
     */

    CustomerDto fetchAccount(String mobileNumber);

    /**
     *
     * @param customerDto
     * @return Boolean
     */
    boolean updateAccount(CustomerDto customerDto);

    /**
     *
     * @param mobileNumber
     * @return boolean
     */
    boolean deleteAccount(String mobileNumber);
}
