// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class KafkaConsumerGroupsTest {

    @Test
    void listKafkaServiceConsumerGroups() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"group_id\":\"sample\",\"members\":-2147483648,\"state\":\"sample\",\"topics\":[\"sample\"]}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"reachability\":\"unreachable\",\"total\":-9007199254740993}");
        mock.client
                .kafkaConsumerGroups()
                .listKafkaServiceConsumerGroups(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups"),
                mock.requests);
    }

    @Test
    void retrieveKafkaServiceConsumerGroup() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"group_id\":\"sample\",\"members\":[{\"assignments\":[{\"partition\":2147483647,\"topic\":\"sample\"}],\"client_id\":\"sample\",\"host\":\"sample\",\"member_id\":\"sample\"}],\"offsets\":[{\"end_offset\":-9007199254740993,\"partition\":-123456789,\"topic\":\"sample\"}],\"protocol\":\"sample\",\"state\":\"sample\"}");
        mock.client
                .kafkaConsumerGroups()
                .retrieveKafkaServiceConsumerGroup(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "group_id");
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id"),
                mock.requests);
    }

    @Test
    void deleteKafkaServiceConsumerGroup() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .kafkaConsumerGroups()
                .deleteKafkaServiceConsumerGroup(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "group_id");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id"),
                mock.requests);
    }

    @Test
    void offsetsResetKafkaServiceConsumerGroup() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"dry_run\":false,\"offsets\":[{\"new_offset\":-9007199254740993,\"partition\":-123456789,\"topic\":\"sample\"}]}");
        mock.client
                .kafkaConsumerGroups()
                .offsetsResetKafkaServiceConsumerGroup(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "group_id",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ResetKafkaConsumerGroupOffsetsRequest.class,
                                "{\"dry_run\":false,\"target\":{\"kind\":\"latest\"},\"topics\":[{\"topic\":\"sample\"}]}"));
        assertEquals(
                List.of(
                        "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id/offsets/reset"),
                mock.requests);
    }
}
