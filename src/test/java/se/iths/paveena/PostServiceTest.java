package se.iths.paveena;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PostServiceTest {

    @Test
    public void testGetPostJson_ReturnsJson_WhenIdIsValid() throws Exception {
        //arange
        HttpFetcher fakeFetcher = new FakeHttpFetcher();
        PostService postService = new PostService(fakeFetcher);

        //act
        String result = postService.getPostJson(1);

        //assert
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.contains("\"id\": 1"));
    }
    @Test
    public void testGetPostJson_ThrowsException_WhenIdIsNegative() {
        //arange
        HttpFetcher fakeFetcher = new FakeHttpFetcher();
        PostService postService = new PostService(fakeFetcher);

        //assert + @
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            postService.getPostJson(-5);
        });
    }
}
