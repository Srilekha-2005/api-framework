
package framework.models;

public class PostBuilder {

    private int userId;
    private String title;
    private String body;

    public PostBuilder userId(int userId) {
        this.userId = userId;
        return this;
    }

    public PostBuilder title(String title) {
        this.title = title;
        return this;
    }

    public PostBuilder body(String body) {
        this.body = body;
        return this;
    }

    public Post build() {
        return new Post(userId, title, body);
    }
}
