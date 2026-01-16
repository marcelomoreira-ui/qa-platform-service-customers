package br.com.claro.qa.platform.customers.clients;

import br.com.claro.qa.platform.core.clients.BaseClient;
import br.com.claro.qa.platform.core.interfaces.CrudOperations;
import br.com.claro.qa.platform.customers.config.EnvironmentConfig;
import br.com.claro.qa.platform.customers.models.Customer;
import io.restassured.response.Response;

import java.lang.reflect.Type;

public class CustomerClient extends BaseClient implements CrudOperations<Customer>{

    @Override
    public Response create(Customer customer) {
        return request()
                .baseUri(EnvironmentConfig.baseUrl())
                .body(customer)
                .post("/customers");
    }

    @Override
    public Response getById(String id) {

        return request()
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
}
