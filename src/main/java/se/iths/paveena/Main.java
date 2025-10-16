package se.iths.paveena;

public class Main {
    public static void main(String[] args) {
    try {
        HttpFetcher fetcher = new RealHttpFetcher();
        PostService service = new PostService(fetcher);

        String json = fetcher.fetchPostById(1);
        System.out.println(json);
        } catch (Exception e) {
        e.printStackTrace();
        }
    }
}
