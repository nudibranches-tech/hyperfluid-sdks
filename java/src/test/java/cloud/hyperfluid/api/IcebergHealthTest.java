// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class IcebergHealthTest {

    @Test
    void checkHealth() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"summary\":{\"delete_files_total\":-9007199254740993,\"reclaimable_files\":-9007199254740993,\"small_files_total\":9007199254740993,\"tables_critical\":9007199254740993,\"tables_healthy\":-9007199254740993,\"tables_measured\":-9007199254740993,\"tables_needing_attention_out_of_scope\":-9007199254740993,\"tables_unknown\":-9007199254740993,\"tables_warning\":-9007199254740993},\"tables\":[{\"findings\":[{\"kind\":\"delete_debt\",\"observed\":12345.6789012345,\"remedy\":\"sample\",\"severity\":\"unknown\",\"threshold\":12345.6789012345}],\"in_maintenance_scope\":true,\"measured_at\":\"2024-03-15T10:30:45.123+02:00\",\"measured_by\":\"sample\",\"partial_measurement\":true,\"schema_name\":\"sample\",\"severity\":\"unknown\",\"short_name\":\"sample\",\"table_name\":\"sample\"}],\"thresholds\":{\"from_schedule\":true,\"small_file_threshold_bytes\":-9007199254740993,\"snapshot_retention_days\":-0.000123456789}}");
        mock.client
                .icebergHealth()
                .checkHealth(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health"),
                mock.requests);
    }

    @Test
    void healthScanDataContainer() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"scan\":{\"data_container_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"tables_failed\":2147483647,\"tables_scanned\":-123456789}}");
        mock.client
                .icebergHealth()
                .healthScanDataContainer(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan"),
                mock.requests);
    }

    @Test
    void retrieveDataContainerHealthScanLatest() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data_container_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"started_at\":\"2023-12-31T23:59:59.999-05:30\",\"status\":\"sample\",\"tables_failed\":-123456789,\"tables_scanned\":123456789}");
        mock.client
                .icebergHealth()
                .retrieveDataContainerHealthScanLatest(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan/latest"),
                mock.requests);
    }

    @Test
    void retrieveDataContainerHealthTable() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"findings\":[{\"kind\":\"history_bloat\",\"observed\":12345.6789012345,\"remedy\":\"sample\",\"severity\":\"critical\",\"threshold\":0.1}],\"in_maintenance_scope\":false,\"measured_at\":\"2024-03-15T10:30:45.123+02:00\",\"measured_by\":\"sample\",\"partial_measurement\":false,\"schema_name\":\"sample\",\"severity\":\"unknown\",\"short_name\":\"sample\",\"table_name\":\"sample\"}");
        mock.client
                .icebergHealth()
                .retrieveDataContainerHealthTable(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "schema_name",
                        "table_name");
        assertEquals(
                List.of(
                        "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/tables/schema_name/table_name"),
                mock.requests);
    }
}
