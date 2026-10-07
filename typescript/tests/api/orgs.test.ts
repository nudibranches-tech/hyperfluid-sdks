// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("orgs.list_data_docks", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"description":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","host":"sample","id":"00000000-0000-0000-0000-000000000000","kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"name":"sample","port":2147483647,"refresh_interval":-2147483648,"service_account_id":"sample","service_account_secret":"sample","slug":"sample","status":"Pending","token_issuer_endpoint":"sample"}]',
  });
  await client.orgs.listDataDocks("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks",
  ]);
});

test("orgs.refresh_data_docks", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"message":"sample","refreshed_count":123456789,"total_count":-2147483648}',
  });
  await client.orgs.refreshDataDocks("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks/refresh",
  ]);
});
