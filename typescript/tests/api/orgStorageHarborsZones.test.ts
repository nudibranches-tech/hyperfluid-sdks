// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("org_storage.harbors.zones.enable_storage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}',
  });
  await client.orgStorage.harbors.zones.enableStorage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "harbor_slug",
    "zone_id"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug/zones/zone_id",
  ]);
});

test("org_storage.harbors.zones.disable_storage", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.orgStorage.harbors.zones.disableStorage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "harbor_slug",
    "zone_id"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug/zones/zone_id",
  ]);
});
