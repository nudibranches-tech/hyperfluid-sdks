// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CustomMetricsQueryRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("monitoring.container_apps.custom_metrics.list_names", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"names":["sample"],"range":"sample","resource_id":"sample"}',
  });
  await client.monitoring.containerApps.customMetrics.listNames(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/names",
  ]);
});

test("monitoring.container_apps.custom_metrics.query", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"end":-9007199254740993,"range":"sample","resource_id":"sample","series":[{"label":"sample","labels":{"alpha":"sample"},"points":[{"ts":9007199254740993}]}],"start":-9007199254740993,"step_seconds":9007199254740993,"truncated":false}',
  });
  await client.monitoring.containerApps.customMetrics.query(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CustomMetricsQueryRequestSerializer.parse(
      parseJson('{"query":"sample","range":"6h"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/query",
  ]);
});
