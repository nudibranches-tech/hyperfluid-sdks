// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("iceberg_health.check_health", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"summary":{"delete_files_total":-9007199254740993,"reclaimable_files":-9007199254740993,"small_files_total":9007199254740993,"tables_critical":9007199254740993,"tables_healthy":-9007199254740993,"tables_measured":-9007199254740993,"tables_needing_attention_out_of_scope":-9007199254740993,"tables_unknown":-9007199254740993,"tables_warning":-9007199254740993},"tables":[{"findings":[{"kind":"delete_debt","observed":12345.6789012345,"remedy":"sample","severity":"unknown","threshold":12345.6789012345}],"in_maintenance_scope":true,"measured_at":"2024-03-15T10:30:45.123+02:00","measured_by":"sample","partial_measurement":true,"schema_name":"sample","severity":"unknown","short_name":"sample","table_name":"sample"}],"thresholds":{"from_schedule":true,"small_file_threshold_bytes":-9007199254740993,"snapshot_retention_days":-0.000123456789}}',
  });
  await client.icebergHealth.checkHealth("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health",
  ]);
});

test("iceberg_health.health_scan_data_container", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"scan":{"data_container_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","tables_failed":2147483647,"tables_scanned":-123456789}}',
  });
  await client.icebergHealth.healthScanDataContainer(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan",
  ]);
});

test("iceberg_health.retrieve_data_container_health_scan_latest", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","tables_failed":-123456789,"tables_scanned":123456789}',
  });
  await client.icebergHealth.retrieveDataContainerHealthScanLatest(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan/latest",
  ]);
});

test("iceberg_health.retrieve_data_container_health_table", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"findings":[{"kind":"history_bloat","observed":12345.6789012345,"remedy":"sample","severity":"critical","threshold":0.1}],"in_maintenance_scope":false,"measured_at":"2024-03-15T10:30:45.123+02:00","measured_by":"sample","partial_measurement":false,"schema_name":"sample","severity":"unknown","short_name":"sample","table_name":"sample"}',
  });
  await client.icebergHealth.retrieveDataContainerHealthTable(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "schema_name",
    "table_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/tables/schema_name/table_name",
  ]);
});
