
package framework.clients;

import framework.models.Post;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PostsClient extends BaseClient {

    private static final Logger logger =
            LoggerFactory.getLogger(PostsClient.class);

    public Response getPost(int id) {
        logger.info("GET /posts/{}", id);
        Response response = requestSpec().get("/posts/" + id);
        logger.info("Response: {}", response.asString());
        return response;
    }

    public Response createPost(Post post) {
        logger.info("Creating post: {}", post.getTitle());
        Response response = requestSpec()
                .contentType("application/json")
                .body(post)
                .post("/posts");
        logger.info("Response: {}", response.asString());
        return response;
    }

    public Response deletePost(int id) {
        logger.info("DELETE /posts/{}", id);
        Response response = requestSpec().delete("/posts/" + id);
        logger.info("Response: {}", response.asString());
        return response;
    }
}
