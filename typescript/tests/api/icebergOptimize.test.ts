// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  RegisterOptimizeRunRequestSerializer,
  UpdateOptimizeRunStatusRequestSerializer,
  UpsertOptimizeConfigRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("iceberg_optimize.create_run", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"previous_snapshots":{"alpha":"sample"},"run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
  });
  await client.icebergOptimize.createRun(
    "optimize_name",
    RegisterOptimizeRunRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, ["POST /api/internal/iceberg-optimize/optimize_name/runs"]);
});

test("iceberg_optimize.update_run_status", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"updated":false}',
  });
  await client.icebergOptimize.updateRunStatus(
    "optimize_name",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateOptimizeRunStatusRequestSerializer.parse(parseJson('{"status":"sample"}'))
  );
  assert.deepEqual(requests, [
    "PATCH /api/internal/iceberg-optimize/optimize_name/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/status",
  ]);
});

test("iceberg_optimize.update_status", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"updated":false}',
  });
  await client.icebergOptimize.updateStatus(
    "optimize_name",
    UpdateOptimizeRunStatusRequestSerializer.parse(parseJson('{"status":"sample"}'))
  );
  assert.deepEqual(requests, [
    "PATCH /api/internal/iceberg-optimize/optimize_name/status",
  ]);
});

test("iceberg_optimize.retrieve_data_container_optimize", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"analyze_statistics_enabled":false,"compact_files_enabled":true,"created_at":"2024-03-15T10:30:45.123+02:00","data_container_id":"00000000-0000-0000-0000-000000000000","exclude_patterns":["sample"],"expire_snapshots_enabled":false,"id":"00000000-0000-0000-0000-000000000000","include_patterns":["sample"],"max_parallel_tables":-2147483648,"remove_orphan_files_enabled":false,"schedule":"sample","skip_unchanged":true,"suspend":true,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.icebergOptimize.retrieveDataContainerOptimize(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize",
  ]);
});

test("iceberg_optimize.update_data_container_optimize", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"analyze_statistics_enabled":false,"compact_files_enabled":true,"created_at":"2024-03-15T10:30:45.123+02:00","data_container_id":"00000000-0000-0000-0000-000000000000","exclude_patterns":["sample"],"expire_snapshots_enabled":false,"id":"00000000-0000-0000-0000-000000000000","include_patterns":["sample"],"max_parallel_tables":-2147483648,"remove_orphan_files_enabled":false,"schedule":"sample","skip_unchanged":true,"suspend":true,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.icebergOptimize.updateDataContainerOptimize(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpsertOptimizeConfigRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize",
  ]);
});

test("iceberg_optimize.delete_data_container_optimize", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.icebergOptimize.deleteDataContainerOptimize(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize",
  ]);
});

test("iceberg_optimize.list_data_container_optimize_history", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","optimize_config_id":"00000000-0000-0000-0000-000000000000","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","trigger_source":"sample"}]',
  });
  await client.icebergOptimize.listDataContainerOptimizeHistory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/history",
  ]);
});

test("iceberg_optimize.retrieve_data_container_optimize_run", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","optimize_config_id":"00000000-0000-0000-0000-000000000000","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","trigger_source":"sample"}',
  });
  await client.icebergOptimize.retrieveDataContainerOptimizeRun(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("iceberg_optimize.list_data_container_optimize_run_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
  });
  await client.icebergOptimize.listDataContainerOptimizeRunLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("iceberg_optimize.retrieve_data_container_optimize_summary", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bytes_reclaimed":9007199254740993,"files_removed":-9007199254740993,"runs_failed":-9007199254740993,"runs_running":9007199254740993,"runs_succeeded":-9007199254740993,"runs_total":9007199254740993,"snapshots_expired":-9007199254740993,"window_days":-2147483648}',
  });
  await client.icebergOptimize.retrieveDataContainerOptimizeSummary(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/summary",
  ]);
});

test("iceberg_optimize.optimize_trigger_data_container", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","optimize_config_id":"00000000-0000-0000-0000-000000000000","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","trigger_source":"sample"}',
  });
  await client.icebergOptimize.optimizeTriggerDataContainer(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/trigger",
  ]);
});
