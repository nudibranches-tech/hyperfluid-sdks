// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class NewsletterTest {

    @Test
    void retrieveUnsubscribe() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/plain", "sample");
        mock.client.newsletter().retrieveUnsubscribe("token");
        assertEquals(List.of("GET /api/v1/newsletter/unsubscribe/token"), mock.requests);
    }

    @Test
    void updateUnsubscribe() throws Exception {
        PerseidMock mock = new PerseidMock(200, "text/plain", "sample");
        mock.client.newsletter().updateUnsubscribe("token");
        assertEquals(List.of("POST /api/v1/newsletter/unsubscribe/token"), mock.requests);
    }
}
