// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class MonitoringTest {

    @Test
    void listFlinkDeploymentLogs() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"30m\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":-9007199254740993}],\"start\":9007199254740993,\"truncated\":false}");
        mock.client
                .monitoring()
                .listFlinkDeploymentLogs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"),
                mock.requests);
    }

    @Test
    void listFlinkDeploymentMetrics() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}");
        mock.client
                .monitoring()
                .listFlinkDeploymentMetrics(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"),
                mock.requests);
    }

    @Test
    void listKafkaReplicationMetrics() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}");
        mock.client
                .monitoring()
                .listKafkaReplicationMetrics(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"),
                mock.requests);
    }

    @Test
    void listAiAgentMetrics() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}");
        mock.client
                .monitoring()
                .listAiAgentMetrics(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"),
                mock.requests);
    }

    @Test
    void listAirflowLogs() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"30m\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":-9007199254740993}],\"start\":9007199254740993,\"truncated\":false}");
        mock.client
                .monitoring()
                .listAirflowLogs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"),
                mock.requests);
    }

    @Test
    void listLogs() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"30m\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":-9007199254740993}],\"start\":9007199254740993,\"truncated\":false}");
        mock.client
                .monitoring()
                .listLogs(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/logs"),
                mock.requests);
    }

    @Test
    void listNextflowRunLogs() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"30m\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":-9007199254740993}],\"start\":9007199254740993,\"truncated\":false}");
        mock.client
                .monitoring()
                .listNextflowRunLogs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"),
                mock.requests);
    }

    @Test
    void retrieveOverview() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}");
        mock.client
                .monitoring()
                .retrieveOverview(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/overview"),
                mock.requests);
    }

    @Test
    void listScheduledQueryMetrics() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"panels\":[{\"id\":\"sample\",\"kind\":\"stat\",\"series\":[{\"label\":\"sample\",\"points\":[{\"ts\":-9007199254740993}]}],\"title\":\"sample\",\"unit\":\"ops_per_second\"}],\"range\":\"sample\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"start\":9007199254740993,\"step_seconds\":-9007199254740993}");
        mock.client
                .monitoring()
                .listScheduledQueryMetrics(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/scheduled-queries/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"),
                mock.requests);
    }
}
