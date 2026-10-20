// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("container_apps.pods.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"containers":["sample"],"image":"sample","name":"sample","phase":"sample","ready":false,"restarts":123456789}]',
  });
  await client.containerApps.pods.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/pods",
  ]);
});

test("container_apps.pods.list_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/event-stream",
    body: "data: sample\n\n",
  });
  for await (const event of await client.containerApps.pods.listLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "pod_name"
  )) {
    void event;
  }
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/pods/pod_name/logs",
  ]);
});
