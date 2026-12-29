// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class KafkaTopicsLiveTopicsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"drift\":\"unmanaged\",\"internal\":false,\"name\":\"sample\",\"partitions\":-2147483648,\"replication_factor\":123456789}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"reachability\":\"unreachable\",\"total\":-9007199254740993}");
        mock.client
                .kafkaTopics()
                .liveTopics()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics"),
                mock.requests);
    }

    @Test
    void adopt() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"config\":{\"alpha\":\"sample\"},\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kafka_service_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"partitions\":-2147483648,\"status\":\"sample\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .kafkaTopics()
                .liveTopics()
                .adopt(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "topic_name");
        assertEquals(
                List.of(
                        "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/adopt"),
                mock.requests);
    }

    @Test
    void listConfigs() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"configs\":[{\"name\":\"sample\",\"read_only\":false,\"sensitive\":true,\"source\":\"sample\"}]}");
        mock.client
                .kafkaTopics()
                .liveTopics()
                .listConfigs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "topic_name");
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/configs"),
                mock.requests);
    }
}
