// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilRunsTest {

    @Test
    void retry() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attempt\":-2147483648,\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"nothing_to_change\":false,\"owner_id\":\"00000000-0000-0000-0000-000000000000\",\"rebased_over\":-123456789,\"status\":\"taken_over\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":9007199254740993,\"tokens_out\":-9007199254740993}");
        mock.client
                .yggdrasil()
                .runs()
                .retry(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(cloud.hyperfluid.models.RetryRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry"),
                mock.requests);
    }

    @Test
    void stop() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attempt\":-2147483648,\"change_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"nothing_to_change\":false,\"owner_id\":\"00000000-0000-0000-0000-000000000000\",\"rebased_over\":-123456789,\"status\":\"taken_over\",\"steps\":[{\"state\":\"active\",\"title\":\"sample\"}],\"task_keys\":[\"sample\"],\"tokens_in\":9007199254740993,\"tokens_out\":-9007199254740993}");
        mock.client
                .yggdrasil()
                .runs()
                .stop(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/stop"),
                mock.requests);
    }

    @Test
    void retrieveTimeline() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"run_id\":\"00000000-0000-0000-0000-000000000000\",\"stages\":[{\"at\":\"2024-03-15T10:30:45.123+02:00\",\"status\":\"queued\"}],\"status\":\"starting\",\"usage\":{\"tokens_in\":9007199254740993,\"tokens_out\":9007199254740993}}");
        mock.client
                .yggdrasil()
                .runs()
                .retrieveTimeline(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/timeline"),
                mock.requests);
    }

    @Test
    void retrieveTranscript() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bytes\":-2147483648,\"complete\":true,\"messages\":[{\"completed\":false,\"content\":\"sample\",\"created_at\":\"sample\",\"id\":\"sample\",\"parts\":[{\"kind\":\"text\",\"text\":\"sample\"}],\"role\":\"assistant\",\"session_id\":\"sample\"}],\"parts\":[{\"kind\":\"message\",\"role\":\"prompt\",\"text\":\"sample\"}],\"run_id\":\"00000000-0000-0000-0000-000000000000\",\"shape\":\"parts\"}");
        mock.client
                .yggdrasil()
                .runs()
                .retrieveTranscript(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/transcript"),
                mock.requests);
    }
}
