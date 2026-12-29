// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class KafkaClientsTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"pending\",\"role\":\"connect\",\"secret_revealable\":false,\"secret_version\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaClients()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .kafkaClients()
                .delete(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"pending\",\"role\":\"connect\",\"secret_revealable\":false,\"secret_version\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaClients()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateKafkaHfClientRequest.class, "{}"));
        assertEquals(
                List.of("PATCH /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void retrieveConnectionInfo() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"audience\":\"sample\",\"cluster_ca_available\":false,\"granted_topics\":[\"sample\"],\"sasl_mechanism\":\"sample\",\"security_protocol\":\"sample\"}");
        mock.client
                .kafkaClients()
                .retrieveConnectionInfo(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/connection-info"),
                mock.requests);
    }

    @Test
    void listKafkaServiceClients() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"ready\",\"role\":\"console\",\"secret_revealable\":false,\"secret_version\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
        mock.client
                .kafkaClients()
                .listKafkaServiceClients(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/clients"),
                mock.requests);
    }

    @Test
    void createKafkaServiceClient() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"phase\":\"pending\",\"role\":\"connect\",\"secret_revealable\":false,\"secret_version\":-2147483648,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaClients()
                .createKafkaServiceClient(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateKafkaHfClientRequest.class,
                                "{\"name\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/clients"),
                mock.requests);
    }
}
