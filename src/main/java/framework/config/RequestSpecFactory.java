package framework.config;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpecFactory {

    public static RequestSpecification create(String baseUrl) {

        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .build();
    }
}