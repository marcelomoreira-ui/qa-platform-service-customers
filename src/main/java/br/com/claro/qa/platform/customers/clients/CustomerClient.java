package br.com.claro.qa.platform.customers.clients;

import br.com.claro.qa.platform.core.clients.BaseClient;
import br.com.claro.qa.platform.core.interfaces.CrudOperations;
import br.com.claro.qa.platform.customers.config.EnvironmentConfig;
import br.com.claro.qa.platform.customers.models.Customer;
import br.com.claro.qa.platform.customers.mocks.CustomerMockStatus;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class CustomerClient extends BaseClient implements CrudOperations<Customer>{
    // método base (uso normal)
    private RequestSpecification customerRequest() {
        return baseRequest();
    }

    // método com controle de mock
    private RequestSpecification customerRequest(CustomerMockStatus mockStatus) {
        RequestSpecification request = baseRequest();

        if (EnvironmentConfig.isMock() && mockStatus != null) {
            request.header("X-Customer-Status", mockStatus.name());
        }

        return request;
    }

    // ===== métodos públicos =====
    @Override
    public Response create(Customer customer) {
        return customerRequest()
                .baseUri(EnvironmentConfig.baseUrl())
                .body(customer)
                .post("/customers");
    }

    @Override
    public Response getById(String id) {

        return customerRequest()
                .baseUri(EnvironmentConfig.baseUrl())
                .get("customers/"+id);
    }

    @Override
    public Response update(String s, Customer customer) {
        return null;
    }

    @Override
    public Response delete(String s) {
        return null;
    }

    // método específico para mock
    public Response getById(String id, CustomerMockStatus mockStatus) {

        return customerRequest(mockStatus)
                .baseUri(EnvironmentConfig.baseUrl())
                .get("customers/"+id);
    }
}
