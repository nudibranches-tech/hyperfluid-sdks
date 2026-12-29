// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class StreamConnectorsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"config\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"has_credentials\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"sample\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"sample\",\"tasks\":[{\"id\":-2147483648,\"state\":\"sample\"}],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
        mock.client
                .streamConnectors()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"config\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"has_credentials\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"sample\",\"tasks\":[{\"id\":2147483647,\"state\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .streamConnectors()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateStreamConnectorRequest.class,
                                "{\"config\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\",\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors"),
                mock.requests);
    }

    @Test
    void listCatalog() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"config_schema\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"default_tasks_max\":123456789,\"direction\":\"sink\",\"display_name\":\"sample\",\"external_endpoint\":false,\"kind\":\"sample\",\"license\":\"sample\",\"max_tasks_max\":123456789,\"plugin_version\":\"sample\"}]");
        mock.client
                .streamConnectors()
                .listCatalog(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors/catalog"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"config\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"has_credentials\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"sample\",\"tasks\":[{\"id\":2147483647,\"state\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .streamConnectors()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .streamConnectors()
                .delete(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"config\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"has_credentials\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"sample\",\"tasks\":[{\"id\":2147483647,\"state\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .streamConnectors()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateStreamConnectorRequest.class, "{}"));
        assertEquals(
                List.of("PATCH /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void createAction() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"config\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"has_credentials\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"sample\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"phase\":\"sample\",\"tasks\":[{\"id\":2147483647,\"state\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .streamConnectors()
                .createAction(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.StreamConnectorActionRequest.class,
                                "{\"action\":\"pause\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6/actions"),
                mock.requests);
    }
}
