package framework.clients;

import framework.config.ConfigManager;
import framework.config.RequestSpecFactory;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BaseClient {

    protected RequestSpecification requestSpec() {

        String baseUrl = ConfigManager.getInstance().getBaseUrl();

        return given()
                .spec(RequestSpecFactory.create(baseUrl));
    }
}