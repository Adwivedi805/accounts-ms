package com.ad.accounts_ms.service.impl;

import com.ad.accounts_ms.dto.AccountsDto;
import com.ad.accounts_ms.dto.CardsDto;
import com.ad.accounts_ms.dto.CustomerDetailsDto;
import com.ad.accounts_ms.dto.LoansDto;
import com.ad.accounts_ms.entity.Accounts;
import com.ad.accounts_ms.entity.Customer;
import com.ad.accounts_ms.exception.ResourceNotFoundException;
import com.ad.accounts_ms.mapper.AccountsMapper;
import com.ad.accounts_ms.mapper.CustomerMapper;
import com.ad.accounts_ms.repository.AccountsRepository;
import com.ad.accounts_ms.repository.CustomerRepository;
import com.ad.accounts_ms.service.ICustomersService;
import com.ad.accounts_ms.service.client.CardsFeignClient;
import com.ad.accounts_ms.service.client.LoansFeignClient;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomersServiceImpl implements ICustomersService {

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;
    private CardsFeignClient cardsFeignClient;
    private LoansFeignClient loansFeignClient;

    /**
     * @param mobileNumber - Input Mobile Number
     *  @param correlationId - Correlation ID value generated at Edge server
     * @return Customer Details based on a given mobileNumber
     */
    @Override
    public CustomerDetailsDto fetchCustomerDetails(String mobileNumber, String correlationId) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber)
        );
        Accounts accounts = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                () -> new ResourceNotFoundException("Account", "customerId", customer.getCustomerId().toString())
        );

        CustomerDetailsDto customerDetailsDto = CustomerMapper.mapToCustomerDetailsDto(customer, new CustomerDetailsDto());
        customerDetailsDto.setAccountsDto(AccountsMapper.mapToAccountsDto(accounts, new AccountsDto()));

        ResponseEntity<LoansDto> loansDtoResponseEntity = loansFeignClient.fetchLoanDetails(correlationId, mobileNumber);
        if(null != loansDtoResponseEntity) {
            customerDetailsDto.setLoansDto(loansDtoResponseEntity.getBody());
        }

        ResponseEntity<CardsDto> cardsDtoResponseEntity = cardsFeignClient.fetchCardDetails(correlationId, mobileNumber);
        if(null != cardsDtoResponseEntity) {
            customerDetailsDto.setCardsDto(cardsDtoResponseEntity.getBody());
        }


        return customerDetailsDto;

    }
}
