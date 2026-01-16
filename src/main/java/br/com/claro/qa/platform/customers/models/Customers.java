package br.com.claro.qa.platform.customers.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Customers {
    private String name;
    private String status;
}