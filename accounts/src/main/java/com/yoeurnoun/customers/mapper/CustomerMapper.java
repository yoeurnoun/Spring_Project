package com.yoeurnoun.customers.mapper;

import com.yoeurnoun.customers.dto.CustomerDto;
import org.apache.ibatis.annotations.Mapper;
import com.yoeurnoun.customers.controller.CustomerResponse;
import java.util.List;

@Mapper
public interface CustomerMapper {
    List<CustomerResponse> findCustomerList();

    CustomerDto findCustomerByNo(String customerNo);

    void registerNewCustomer(CustomerDto dto);

    boolean updateCustomer(CustomerDto dto);
}
