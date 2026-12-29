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
                        "{\"authorization\":\"grants\",\"broker_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"min_insync_replicas\":-123456789,\"name\":\"sample\",\"replication_factor\":-2147483648,\"schema_registry_enabled\":false,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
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
                        "{\"authorization\":\"grants\",\"broker_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"min_insync_replicas\":-123456789,\"name\":\"sample\",\"replication_factor\":-2147483648,\"schema_registry_enabled\":false,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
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
    void retrieveClusterCa() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"pem\":\"sample\"}");
        mock.client
                .kafkaServices()
                .retrieveClusterCa(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/cluster-ca"),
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
    void nodePoolMigration() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"phase\":\"sample\"}");
        mock.client
                .kafkaServices()
                .nodePoolMigration(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/node-pool-migration"),
                mock.requests);
    }

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"authorization\":\"grants\",\"broker_replicas\":2147483647,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"min_insync_replicas\":-123456789,\"name\":\"sample\",\"replication_factor\":2147483647,\"schema_registry_enabled\":true,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":-123456789,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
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
                        "{\"authorization\":\"grants\",\"broker_replicas\":-2147483648,\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"description\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"min_insync_replicas\":-123456789,\"name\":\"sample\",\"replication_factor\":-2147483648,\"schema_registry_enabled\":false,\"slug\":\"sample\",\"status\":\"sample\",\"storage_size_gb\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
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
