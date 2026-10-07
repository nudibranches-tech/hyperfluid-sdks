// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ChangelogsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"entries\":[{\"announce\":false,\"body_markdown\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"published_at\":\"2024-03-15T10:30:45.123+02:00\",\"title\":\"sample\",\"version\":\"sample\"}]}");
        mock.client.changelogs().list();
        assertEquals(List.of("GET /api/v1/changelogs"), mock.requests);
    }
}
