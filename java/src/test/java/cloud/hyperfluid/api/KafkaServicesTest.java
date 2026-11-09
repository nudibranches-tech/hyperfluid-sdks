// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class KafkaServicesTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"broker_replicas\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"min_insync_replicas\":-2147483648,\"name\":\"sample\",\"replication_factor\":2147483647,\"schema_registry_enabled\":true,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":2147483647,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaServices()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteKafkaHfService() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .kafkaServices()
                .deleteKafkaHfService(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"broker_replicas\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"min_insync_replicas\":-2147483648,\"name\":\"sample\",\"replication_factor\":2147483647,\"schema_registry_enabled\":true,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":2147483647,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaServices()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateKafkaHfServiceRequest.class, "{}"));
        assertEquals(
                List.of("PATCH /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void retrieveLastBundle() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/octet-stream", "sample");
        assertEquals(
                "sample",
                new String(
                        mock.client
                                .kafkaServices()
                                .retrieveLastBundle(
                                        java.util.UUID.fromString(
                                                "3fa85f64-5717-4562-b3fc-2c963f66afa6"))
                                .bytes(),
                        java.nio.charset.StandardCharsets.UTF_8));
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/last-bundle"),
                mock.requests);
    }

    @Test
    void retrieveMetadata() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{}");
        mock.client
                .kafkaServices()
                .retrieveMetadata(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/metadata"),
                mock.requests);
    }

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"broker_replicas\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"min_insync_replicas\":-2147483648,\"name\":\"sample\",\"replication_factor\":2147483647,\"schema_registry_enabled\":true,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":2147483647,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]");
        mock.client
                .kafkaServices()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"broker_replicas\":123456789,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"min_insync_replicas\":-2147483648,\"name\":\"sample\",\"replication_factor\":2147483647,\"schema_registry_enabled\":true,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":2147483647,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaServices()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateKafkaHfServiceRequest.class,
                                "{\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services"),
                mock.requests);
    }

    @Test
    void deleteKafkaHfServiceByHarbor() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .kafkaServices()
                .deleteKafkaHfServiceByHarbor(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
