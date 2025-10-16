package se.iths.paveena;

public class FakeHttpFetcher implements HttpFetcher {

    @Override
    public String fetchPostById(int postId) {
        return """   
        {
            "userId": 1,
            "id": %d,
            "title": "Test Title",
            "body": "Test Body"
        }
        """.formatted(postId);
    }
}