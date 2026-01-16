package br.com.claro.qa.platform.customers.tests;

import br.com.claro.qa.platform.customers.clients.CustomerClient;
import br.com.claro.qa.platform.customers.models.Customer;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;

public class CreateCustomerTest {

    private final CustomerClient client = new CustomerClient();

    @Test
    public void deveCriarClienteComSucesso() {

        Customer body = Customer.builder()
                .name("João")
                .status("ACTIVE")
                .build();

        client.create(body)
                .then()
                .statusCode(201)
                .body("status", equalTo("ACTIVE"));
    }
}

