// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("monitoring.dev_workstations.list_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"30m","resource_id":"sample","resource_type":"sample","sources":[{"hits":-9007199254740993}],"start":9007199254740993,"truncated":false}',
  });
  await client.monitoring.devWorkstations.listLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("monitoring.dev_workstations.list_metrics", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
  });
  await client.monitoring.devWorkstations.listMetrics(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics",
  ]);
});

test("monitoring.dev_workstations.retrieve_setup_report", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"outcome":"succeeded","output_truncated":false,"script_output":["sample"]}',
  });
  await client.monitoring.devWorkstations.retrieveSetupReport(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/setup-report",
  ]);
});
