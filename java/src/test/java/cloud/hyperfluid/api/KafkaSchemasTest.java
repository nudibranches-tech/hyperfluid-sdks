// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class KafkaSchemasTest {

    @Test
    void listKafkaServiceLiveTopicSchemas() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{}");
        mock.client
                .kafkaSchemas()
                .listKafkaServiceLiveTopicSchemas(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "topic_name");
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/schemas"),
                mock.requests);
    }
}
