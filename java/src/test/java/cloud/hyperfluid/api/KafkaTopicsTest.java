// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class KafkaTopicsTest {

    @Test
    void retrieveKafkaServiceBroker() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"brokers\":[{\"host\":\"sample\",\"id\":-2147483648,\"port\":2147483647}],\"partition_count\":9007199254740993,\"reachability\":\"unreachable\",\"topic_count\":9007199254740993}");
        mock.client
                .kafkaTopics()
                .retrieveKafkaServiceBroker(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/broker"),
                mock.requests);
    }
}
