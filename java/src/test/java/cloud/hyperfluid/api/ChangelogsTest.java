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
                        "{\"entries\":[{\"acknowledged\":false,\"announce\":false,\"body_markdown\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"published_at\":\"2023-12-31T23:59:59.999-05:30\",\"title\":\"sample\",\"version\":\"sample\"}]}");
        mock.client.changelogs().list();
        assertEquals(List.of("GET /api/v1/changelogs"), mock.requests);
    }

    @Test
    void createAcknowledgement() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .changelogs()
                .createAcknowledgement(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AcknowledgeChangelogsRequest.class,
                                "{\"entry_ids\":[\"00000000-0000-0000-0000-000000000000\"]}"));
        assertEquals(List.of("POST /api/v1/changelogs/acknowledgements"), mock.requests);
    }
}
