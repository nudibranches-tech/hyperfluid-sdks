// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class IcebergOptimizeTest {

    @Test
    void createRun() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"previous_snapshots\":{\"alpha\":\"sample\"},\"run_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}");
        mock.client
                .icebergOptimize()
                .createRun(
                        "optimize_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RegisterOptimizeRunRequest.class, "{}"));
        assertEquals(
                List.of("POST /api/internal/iceberg-optimize/optimize_name/runs"), mock.requests);
    }

    @Test
    void updateRunStatus() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"updated\":false}");
        mock.client
                .icebergOptimize()
                .updateRunStatus(
                        "optimize_name",
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateOptimizeRunStatusRequest.class,
                                "{\"status\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/internal/iceberg-optimize/optimize_name/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/status"),
                mock.requests);
    }

    @Test
    void updateStatus() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"updated\":false}");
        mock.client
                .icebergOptimize()
                .updateStatus(
                        "optimize_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateOptimizeRunStatusRequest.class,
                                "{\"status\":\"sample\"}"));
        assertEquals(
                List.of("PATCH /api/internal/iceberg-optimize/optimize_name/status"),
                mock.requests);
    }

    @Test
    void retrieveDataContainerOptimize() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"analyze_statistics_enabled\":false,\"compact_files_enabled\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"exclude_patterns\":[\"sample\"],\"expire_snapshots_enabled\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"include_patterns\":[\"sample\"],\"max_parallel_tables\":-2147483648,\"remove_orphan_files_enabled\":false,\"schedule\":\"sample\",\"skip_unchanged\":true,\"suspend\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .icebergOptimize()
                .retrieveDataContainerOptimize(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize"),
                mock.requests);
    }

    @Test
    void updateDataContainerOptimize() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"analyze_statistics_enabled\":false,\"compact_files_enabled\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"exclude_patterns\":[\"sample\"],\"expire_snapshots_enabled\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"include_patterns\":[\"sample\"],\"max_parallel_tables\":-2147483648,\"remove_orphan_files_enabled\":false,\"schedule\":\"sample\",\"skip_unchanged\":true,\"suspend\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .icebergOptimize()
                .updateDataContainerOptimize(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpsertOptimizeConfigRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize"),
                mock.requests);
    }

    @Test
    void deleteDataContainerOptimize() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .icebergOptimize()
                .deleteDataContainerOptimize(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize"),
                mock.requests);
    }

    @Test
    void listDataContainerOptimizeHistory() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"optimize_config_id\":\"00000000-0000-0000-0000-000000000000\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"trigger_source\":\"sample\"}]");
        mock.client
                .icebergOptimize()
                .listDataContainerOptimizeHistory(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/history"),
                mock.requests);
    }

    @Test
    void retrieveDataContainerOptimizeRun() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"optimize_config_id\":\"00000000-0000-0000-0000-000000000000\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"trigger_source\":\"sample\"}");
        mock.client
                .icebergOptimize()
                .retrieveDataContainerOptimizeRun(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listDataContainerOptimizeRunLogs() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"end\":-9007199254740993,\"entries\":[{\"message\":\"sample\",\"ts\":\"sample\"}],\"histogram\":[{\"count\":9007199254740993,\"ts\":-9007199254740993}],\"limit\":123456789,\"range\":\"1h\",\"resource_id\":\"sample\",\"resource_type\":\"sample\",\"sources\":[{\"hits\":9007199254740993}],\"start\":-9007199254740993,\"truncated\":true}");
        mock.client
                .icebergOptimize()
                .listDataContainerOptimizeRunLogs(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"),
                mock.requests);
    }

    @Test
    void retrieveDataContainerOptimizeSummary() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bytes_reclaimed\":9007199254740993,\"files_removed\":-9007199254740993,\"runs_failed\":-9007199254740993,\"runs_running\":9007199254740993,\"runs_succeeded\":-9007199254740993,\"runs_total\":9007199254740993,\"snapshots_expired\":-9007199254740993,\"window_days\":-2147483648}");
        mock.client
                .icebergOptimize()
                .retrieveDataContainerOptimizeSummary(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/summary"),
                mock.requests);
    }

    @Test
    void optimizeTriggerDataContainer() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"optimize_config_id\":\"00000000-0000-0000-0000-000000000000\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"trigger_source\":\"sample\"}");
        mock.client
                .icebergOptimize()
                .optimizeTriggerDataContainer(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/trigger"),
                mock.requests);
    }
}
