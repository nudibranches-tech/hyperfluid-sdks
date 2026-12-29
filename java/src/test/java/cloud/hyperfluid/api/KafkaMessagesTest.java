// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class KafkaMessagesTest {

    @Test
    void createKafkaServiceLiveTopicMessage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"offset\":-9007199254740993,\"partition\":123456789,\"timestamp_ms\":-9007199254740993}");
        mock.client
                .kafkaMessages()
                .createKafkaServiceLiveTopicMessage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "topic_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ProduceKafkaMessageRequest.class,
                                "{\"value\":\"sample\",\"value_encoding\":\"json\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/messages"),
                mock.requests);
    }
}
