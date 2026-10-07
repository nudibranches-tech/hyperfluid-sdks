// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class OpenDataTest {

    @Test
    void retrieveCatalog() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"datasets\":[{\"columns\":[{\"description\":\"sample\",\"name\":\"sample\",\"trino_type\":\"sample\"}],\"csv_delimiter\":\"sample\",\"description\":\"sample\",\"estimated_size_mb\":2147483647,\"id\":\"sample\",\"license\":\"sample\",\"name\":\"sample\",\"provider\":\"sample\",\"update_frequency\":\"sample\",\"url\":\"sample\"}]}");
        mock.client.openData().retrieveCatalog();
        assertEquals(List.of("GET /api/v1/open-data/catalog"), mock.requests);
    }

    @Test
    void listConnectors() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connectors\":[{\"category\":\"sample\",\"description\":\"sample\",\"params_schema\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"region\":\"sample\",\"slug\":\"sample\",\"title\":\"sample\"}]}");
        mock.client.openData().listConnectors();
        assertEquals(List.of("GET /api/v1/opendata/connectors"), mock.requests);
    }

    @Test
    void createIngestion() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"org_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":true,\"suspended\":false,\"type\":\"sample\"}");
        mock.client
                .openData()
                .createIngestion(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateConnectorIngestRequest.class,
                                "{\"connector_slug\":\"sample\",\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"params\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"pipeline\":{\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"organization_slug\":\"sample\"},\"schema_name\":\"sample\",\"table_name\":\"sample\"}"));
        assertEquals(List.of("POST /api/v1/opendata/ingestions"), mock.requests);
    }
}
