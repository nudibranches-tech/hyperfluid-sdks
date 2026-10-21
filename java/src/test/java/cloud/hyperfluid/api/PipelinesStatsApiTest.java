// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class PipelinesStatsApiTest {

    @Test
    void getPipelinesStats() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"active\":-9007199254740993,\"by_type\":[{\"count\":-9007199254740993,\"type\":\"sample\"}],\"recent\":[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"org_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"status\":false,\"suspended\":false,\"type\":\"sample\"}],\"suspended\":9007199254740993,\"total\":-9007199254740993}");
        mock.client
                .pipelines()
                .stats()
                .getPipelinesStats(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/stats"),
                mock.requests);
    }

    @Test
    void getPipelineStats() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"completed_runs\":-9007199254740993,\"failed_runs\":9007199254740993,\"total_failures\":9007199254740993,\"total_runs\":-9007199254740993}");
        mock.client
                .pipelines()
                .stats()
                .getPipelineStats(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/stats"),
                mock.requests);
    }
}
