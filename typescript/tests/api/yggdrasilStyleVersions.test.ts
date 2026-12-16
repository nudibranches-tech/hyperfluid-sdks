// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("yggdrasil.style.versions.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"published_at":"2024-03-15T10:30:45.123+02:00","published_by":"00000000-0000-0000-0000-000000000000","published_by_name":"sample","theme_sha256":"sample","version":2147483647}]',
  });
  await client.yggdrasil.style.versions.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/versions",
  ]);
});

test("yggdrasil.style.versions.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"published_at":"2023-12-31T23:59:59.999-05:30","published_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","published_by_name":"sample","theme_sha256":"sample","version":123456789,"contrast":{"pairs":[{"bg":"accent-strong","fg":"success-surface","min":-0.000123456789,"pass":false,"ratio":0.1}],"pass":false},"ui_version":"sample","values":{}}',
  });
  await client.yggdrasil.style.versions.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    1
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/versions/1",
  ]);
});

test("yggdrasil.style.versions.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.yggdrasil.style.versions.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    1
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/versions/1",
  ]);
});
