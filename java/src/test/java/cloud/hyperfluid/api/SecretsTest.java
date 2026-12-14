// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SecretsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"current_path\":\"sample\",\"secrets\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"scope\":\"user\",\"secret_path\":\"sample\",\"secret_type\":\"oci_registry_config\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"total\":9007199254740993}");
        mock.client
                .secrets()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"scope\":\"user\",\"secret_path\":\"sample\",\"secret_type\":\"scm_credential\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .secrets()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateSecretRequestBody.class,
                                "{\"name\":\"sample\",\"secret_type\":\"plaintext\",\"value\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}"));
        assertEquals(
                List.of("POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets"),
                mock.requests);
    }

    @Test
    void count() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"count\":-9007199254740993}");
        mock.client
                .secrets()
                .count(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/count"),
                mock.requests);
    }

    @Test
    void listTags() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"tags\":[\"sample\"]}");
        mock.client
                .secrets()
                .listTags(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/tags"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"scope\":\"user\",\"secret_path\":\"sample\",\"secret_type\":\"scm_credential\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .secrets()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"scope\":\"user\",\"secret_path\":\"sample\",\"secret_type\":\"scm_credential\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .secrets()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateSecretRequestBody.class, "{}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .secrets()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void retrieveValue() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"name\":\"sample\",\"value\":{\"type\":\"plaintext\",\"value\":\"sample\"}}");
        mock.client
                .secrets()
                .retrieveValue(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6/value"),
                mock.requests);
    }
}
