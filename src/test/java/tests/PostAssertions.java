package tests;

import framework.models.Post;
import io.restassured.response.Response;
import org.testng.Assert;

public class PostAssertions {

    public static void assertValidPost(Response response, Post post) {

        Assert.assertEquals(response.statusCode(), 201);

        Assert.assertEquals(
                response.jsonPath().getInt("userId"),
                post.getUserId()
        );

        Assert.assertEquals(
                response.jsonPath().getString("title"),
                post.getTitle()
        );

        Assert.assertEquals(
                response.jsonPath().getString("body"),
                post.getBody()
        );

        Assert.assertNotNull(response.jsonPath().get("id"));
    }
}