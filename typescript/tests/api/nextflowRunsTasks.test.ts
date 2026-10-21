// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("nextflow.runs.tasks.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"name":"sample","phase":"sample"}]',
  });
  await client.nextflow.runs.tasks.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/tasks",
  ]);
});

test("nextflow.runs.tasks.list_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/event-stream",
    body: "data: sample\n\n",
  });
  for await (const event of await client.nextflow.runs.tasks.listLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pod_name"
  )) {
    void event;
  }
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/tasks/pod_name/logs",
  ]);
});
