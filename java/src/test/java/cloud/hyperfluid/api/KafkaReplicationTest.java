// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class KafkaReplicationTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connectors\":[{\"name\":\"sample\",\"state\":\"sample\",\"tasks\":[{\"id\":-2147483648,\"state\":\"sample\"}]}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"phase\":\"pending\",\"source_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"topics_pattern\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaReplication()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .kafkaReplication()
                .delete(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connectors\":[{\"name\":\"sample\",\"state\":\"sample\",\"tasks\":[{\"id\":-2147483648,\"state\":\"sample\"}]}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"phase\":\"pending\",\"source_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"topics_pattern\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaReplication()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateKafkaHfReplicationRequest.class,
                                "{}"));
        assertEquals(
                List.of("PATCH /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"connectors\":[{\"name\":\"sample\",\"state\":\"sample\",\"tasks\":[{\"id\":123456789,\"state\":\"sample\"}]}],\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"phase\":\"running\",\"source_kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"target_kafka_service_id\":\"00000000-0000-0000-0000-000000000000\",\"topics_pattern\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
        mock.client
                .kafkaReplication()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-replications"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connectors\":[{\"name\":\"sample\",\"state\":\"sample\",\"tasks\":[{\"id\":-2147483648,\"state\":\"sample\"}]}],\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"phase\":\"pending\",\"source_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"topics_pattern\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaReplication()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateKafkaHfReplicationRequest.class,
                                "{\"name\":\"sample\",\"source_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"topics_pattern\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-replications"),
                mock.requests);
    }
}
