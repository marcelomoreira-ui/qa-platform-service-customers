package br.com.claro.qa.platform.customers.clients;

import br.com.claro.qa.platform.core.clients.BaseClient;
import br.com.claro.qa.platform.customers.config.EnvironmentConfig;
import br.com.claro.qa.platform.customers.models.Customers;
import io.restassured.response.Response;

public class CustomerClient extends BaseClient{

    public Response create(){
        return request()
                .baseUri(EnvironmentConfig.baseUrl())
                .get("/customers/123");
    }

}
