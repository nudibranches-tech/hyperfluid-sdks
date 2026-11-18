// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("pipelines.runs.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"runs":[{"average_step_duration_millis":-9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","failures":9007199254740993,"files_processed":9007199254740993,"files_scanned":-9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_heartbeat_at":"2023-12-31T23:59:59.999-05:30","organization_id":"00000000-0000-0000-0000-000000000000","pipeline_id":"00000000-0000-0000-0000-000000000000","run_duration_millis":-9007199254740993,"status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
  });
  await client.pipelines.runs.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs",
  ]);
});

test("pipelines.runs.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"run":{"average_step_duration_millis":-9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","failures":9007199254740993,"files_processed":9007199254740993,"files_scanned":-9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_heartbeat_at":"2023-12-31T23:59:59.999-05:30","organization_id":"00000000-0000-0000-0000-000000000000","pipeline_id":"00000000-0000-0000-0000-000000000000","run_duration_millis":-9007199254740993,"status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}}',
  });
  await client.pipelines.runs.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("pipelines.runs.list_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"30m","resource_id":"sample","resource_type":"sample","sources":[{"hits":-9007199254740993}],"start":9007199254740993,"truncated":false}',
  });
  await client.pipelines.runs.listLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});
