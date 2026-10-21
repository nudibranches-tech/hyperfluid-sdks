// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("iceberg_health.scan.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"scan":{"data_container_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","tables_failed":2147483647,"tables_scanned":-123456789}}',
  });
  await client.icebergHealth.scan.create("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan",
  ]);
});

test("iceberg_health.scan.retrieve_latest", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","tables_failed":-123456789,"tables_scanned":123456789}',
  });
  await client.icebergHealth.scan.retrieveLatest("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan/latest",
  ]);
});
