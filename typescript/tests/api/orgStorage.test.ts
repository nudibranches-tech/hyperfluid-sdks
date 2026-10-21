// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, PatchOrgStorageRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("org_storage.retrieve_organization_storage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":-123456789,"storage_quota_gb":-2147483648}',
  });
  await client.orgStorage.retrieveOrganizationStorage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage",
  ]);
});

test("org_storage.update_organization_storage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":-123456789,"storage_quota_gb":-2147483648}',
  });
  await client.orgStorage.updateOrganizationStorage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchOrgStorageRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage",
  ]);
});
