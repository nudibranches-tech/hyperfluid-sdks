// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class IcebergOptimizeTest {

    @Test
    void retrieveDataContainerOptimize() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"analyze_statistics_enabled\":false,\"compact_files_enabled\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"exclude_patterns\":[\"sample\"],\"expire_snapshots_enabled\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"include_patterns\":[\"sample\"],\"max_parallel_tables\":-2147483648,\"remove_orphan_files_enabled\":false,\"schedule\":\"sample\",\"skip_unchanged\":false,\"suspend\":true,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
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
                        "{\"analyze_statistics_enabled\":false,\"compact_files_enabled\":true,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"exclude_patterns\":[\"sample\"],\"expire_snapshots_enabled\":false,\"id\":\"00000000-0000-0000-0000-000000000000\",\"include_patterns\":[\"sample\"],\"max_parallel_tables\":-2147483648,\"remove_orphan_files_enabled\":false,\"schedule\":\"sample\",\"skip_unchanged\":false,\"suspend\":true,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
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
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"optimize_config_id\":\"00000000-0000-0000-0000-000000000000\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"trigger_source\":\"sample\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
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
