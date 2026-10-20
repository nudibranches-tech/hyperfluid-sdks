// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("org_storage.zones.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"driver":"cephRgw","enabled":false,"grant_primary":true,"granted":false,"name":"sample","primary":false,"ready":true,"s3_gateway_enabled":false,"zone_id":"sample"}]',
  });
  await client.orgStorage.zones.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones",
  ]);
});

test("org_storage.zones.enable", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":-123456789,"storage_quota_gb":-2147483648}',
  });
  await client.orgStorage.zones.enable("3fa85f64-5717-4562-b3fc-2c963f66afa6", "zone_id");
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones/zone_id",
  ]);
});
