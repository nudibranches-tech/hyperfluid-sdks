// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class KafkaClientsSecretTest {

    @Test
    void reveal() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"audience\":\"sample\",\"client_secret\":\"sample\",\"keycloak_client_id\":\"sample\",\"token_endpoint\":\"sample\"}");
        mock.client
                .kafkaClients()
                .secret()
                .reveal(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/secret/reveal"),
                mock.requests);
    }

    @Test
    void rotate() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .kafkaClients()
                .secret()
                .rotate(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/secret/rotate"),
                mock.requests);
    }
}
