// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  PatchOrgStorageRequestSerializer,
  PatchHarborStorageBindingRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("org_storage.retrieve_organization_storage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":2147483647,"storage_quota_gb":-2147483648}',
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
    body: '{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":2147483647,"storage_quota_gb":-2147483648}',
  });
  await client.orgStorage.updateOrganizationStorage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchOrgStorageRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage",
  ]);
});

test("org_storage.list_organization_storage_harbors", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}]',
  });
  await client.orgStorage.listOrganizationStorageHarbors(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors",
  ]);
});

test("org_storage.update_organization_storage_harbor", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}',
  });
  await client.orgStorage.updateOrganizationStorageHarbor(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "harbor_slug",
    PatchHarborStorageBindingRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug",
  ]);
});

test("org_storage.list_organization_storage_zones", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"enabled":true,"name":"sample","primary":false,"ready":true,"s3_gateway_enabled":false,"zone_id":"sample"}]',
  });
  await client.orgStorage.listOrganizationStorageZones(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones",
  ]);
});

test("org_storage.enable_zone", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":2147483647,"storage_quota_gb":-2147483648}',
  });
  await client.orgStorage.enableZone("3fa85f64-5717-4562-b3fc-2c963f66afa6", "zone_id");
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones/zone_id",
  ]);
});
