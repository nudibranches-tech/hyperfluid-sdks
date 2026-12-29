// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("deferred_inference.async_files.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"api_key_id":"00000000-0000-0000-0000-000000000000","bytes":9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","expires_at":"2024-03-15T10:30:45.123+02:00","filename":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","public_id":"sample","purpose":"batch_output","site":"sample","state":"uploading"}],"has_more":true}',
  });
  await client.deferredInference.asyncFiles.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-files",
  ]);
});

test("deferred_inference.async_files.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_key_id":"00000000-0000-0000-0000-000000000000","bytes":-9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","expires_at":"2024-03-15T10:30:45.123+02:00","filename":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","public_id":"sample","purpose":"batch_output","site":"sample","state":"uploading"}',
  });
  await client.deferredInference.asyncFiles.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-files/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
