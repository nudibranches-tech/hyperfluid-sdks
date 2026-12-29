// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class KafkaAccessesTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"full_access\":false,\"grants\":[{\"name\":\"sample\",\"operations\":[\"delete\"],\"pattern_type\":\"literal\",\"resource_type\":\"topic\"}],\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaAccesses()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .kafkaAccesses()
                .delete(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"full_access\":false,\"grants\":[{\"name\":\"sample\",\"operations\":[\"delete\"],\"pattern_type\":\"literal\",\"resource_type\":\"topic\"}],\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaAccesses()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateKafkaHfAccessRequest.class, "{}"));
        assertEquals(
                List.of("PATCH /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listKafkaServiceAccesses() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"full_access\":true,\"grants\":[{\"name\":\"sample\",\"operations\":[\"write\"],\"pattern_type\":\"prefixed\",\"resource_type\":\"topic\"}],\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"deleting\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
        mock.client
                .kafkaAccesses()
                .listKafkaServiceAccesses(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/accesses"),
                mock.requests);
    }

    @Test
    void createKafkaServiceAccess() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"full_access\":false,\"grants\":[{\"name\":\"sample\",\"operations\":[\"delete\"],\"pattern_type\":\"literal\",\"resource_type\":\"topic\"}],\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"failed\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaAccesses()
                .createKafkaServiceAccess(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateKafkaHfAccessRequest.class,
                                "{\"client_id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/accesses"),
                mock.requests);
    }
}
