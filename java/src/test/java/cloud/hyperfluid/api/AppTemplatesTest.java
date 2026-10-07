// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AppTemplatesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"singleton\":false,\"spec\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":\"sample\"}]");
        mock.client.appTemplates().list();
        assertEquals(List.of("GET /api/v1/app-templates"), mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"singleton\":false,\"spec\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"version\":\"sample\"}");
        mock.client.appTemplates().retrieve("name", "version");
        assertEquals(List.of("GET /api/v1/app-templates/name/version"), mock.requests);
    }

    @Test
    void retrieveCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.appTemplates().retrieveCrd("name", "version");
        assertEquals(List.of("GET /api/v1/app-templates/name/version/crd"), mock.requests);
    }
}
