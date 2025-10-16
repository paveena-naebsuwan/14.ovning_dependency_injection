package se.iths.paveena;

public class PostService implements HttpFetcher {
    private HttpFetcher httpFetcher;


    public PostService(HttpFetcher httpFetcher) {
        this.httpFetcher = httpFetcher;
    }

    @Override
    public String fetchPostById(int postId) throws Exception {
        return httpFetcher.fetchPostById(postId);
    }

    public String getPostJson(int postId) throws Exception {
        if (postId < 0) {
            throw new IllegalArgumentException();
        }
        return httpFetcher.fetchPostById(postId);
    }
}
