
package framework.clients;
import framework.config.RequestSpecFactory;
import framework.config.ConfigManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.LogConfig;

import static io.restassured.RestAssured.given;

public class BaseClient {

    private static final RequestSpecification REQUEST_SPEC =
            RequestSpecFactory.create(ConfigManager.getInstance().getBaseUrl());

    protected RequestSpecification requestSpec() {
        return given().spec(REQUEST_SPEC);
    }
}
