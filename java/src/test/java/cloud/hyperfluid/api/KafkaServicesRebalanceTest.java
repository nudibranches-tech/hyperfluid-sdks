// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class KafkaServicesRebalanceTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"state\":\"sample\"}");
        mock.client
                .kafkaServices()
                .rebalance()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"state\":\"sample\"}");
        mock.client
                .kafkaServices()
                .rebalance()
                .create(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance"),
                mock.requests);
    }

    @Test
    void approve() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"state\":\"sample\"}");
        mock.client
                .kafkaServices()
                .rebalance()
                .approve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ApproveKafkaRebalanceRequest.class,
                                "{\"request_id\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance/approve"),
                mock.requests);
    }
}
