// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateApiKeyRequestSerializer,
  SetApiKeyRateLimitsRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("api_keys.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_prefix":"sample","name":"sample","scopes":["sample"]}]',
  });
  await client.apiKeys.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/api-keys",
  ]);
});

test("api_keys.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","key":"sample","key_prefix":"sample","name":"sample","scopes":["sample"]}',
  });
  await client.apiKeys.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateApiKeyRequestSerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/api-keys",
  ]);
});

test("api_keys.revoke", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.apiKeys.revoke(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/api-keys/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("api_keys.update_rate_limits", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_prefix":"sample","name":"sample","scopes":["sample"]}',
  });
  await client.apiKeys.updateRateLimits(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetApiKeyRateLimitsRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/api-keys/3fa85f64-5717-4562-b3fc-2c963f66afa6/rate-limits",
  ]);
});
