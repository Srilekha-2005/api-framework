
package tests;

import framework.models.Post;
import framework.clients.PostsClient;
import framework.models.PostBuilder;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

@Listeners(ExtentReportListener.class)
public class ProductTest {

    @DataProvider(name = "postData")
    public Object[][] getPostData() throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("testdata/products.json");

        JsonNode posts = mapper.readTree(input);

        Object[][] data = new Object[posts.size()][1];

        for (int i = 0; i < posts.size(); i++) {
            data[i][0] = new PostBuilder()
                    .userId(posts.get(i).get("userId").asInt())
                    .title(posts.get(i).get("title").asText())
                    .body(posts.get(i).get("body").asText())
                    .build();
        }

        return data;
    }

    @Test
    public void verifyGetPost() {

        PostsClient client = new PostsClient();

        Reporter.log("Request: GET /posts/1", true);

        Response response = client.getPost(1);

        Reporter.log("Response: " + response.asString(), true);

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), 1);
        Assert.assertEquals(
                response.jsonPath().getString("title") != null,
                true
        );
    }

    @Test(dataProvider = "postData")
    public void verifyCreatePost(Post post) {

        PostsClient client = new PostsClient();

        Reporter.log("Request: POST /posts", true);
        Reporter.log("Request body: userId=" + post.getUserId()
                + ", title=" + post.getTitle()
                + ", body=" + post.getBody(), true);

        Response response = client.createPost(post);

        Reporter.log("Response: " + response.asString(), true);

        PostAssertions.assertValidPost(response, post);
    }
}
