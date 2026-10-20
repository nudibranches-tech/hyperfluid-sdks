// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, LaunchNextflowRunRequestBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("nextflow.runs.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","nextflow_id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","pipeline":"sample","profiles":["sample"],"status":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}]',
  });
  await client.nextflow.runs.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs",
  ]);
});

test("nextflow.runs.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","nextflow_id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","pipeline":"sample","profiles":["sample"],"status":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.nextflow.runs.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    LaunchNextflowRunRequestBodySerializer.parse(parseJson('{"pipeline":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs",
  ]);
});

test("nextflow.runs.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","name":"sample","nextflow_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","pipeline":"sample","profiles":["sample"],"status":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.nextflow.runs.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("nextflow.runs.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.nextflow.runs.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("nextflow.runs.cancel", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.nextflow.runs.cancel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel",
  ]);
});

test("nextflow.runs.list_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/event-stream",
    body: "data: sample\n\n",
  });
  for await (const event of await client.nextflow.runs.listLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  )) {
    void event;
  }
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});
