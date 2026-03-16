import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.core.CountRequest;
import org.elasticsearch.client.core.CountResponse;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class FlattenedRollingUpgradeIT {
    // ... existing code ... 

    @Test
    public void testIndexing() throws IOException, InterruptedException {
        try (RestHighLevelClient client = new RestHighLevelClient(clientSettings)) {
            // ... existing test code ... 

            // Check the count of documents in the index after the upgrade
            CountRequest countRequest = new CountRequest("my_index");
            CountResponse countResponse = client.count(countRequest, RequestOptions.DEFAULT);
            assertEquals(1, countResponse.getCount());
        }
    }

    // ... existing code ... 
}