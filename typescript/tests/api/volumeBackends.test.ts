// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, HarborStorageBudgetSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("volume_backends.retrieve_organization_harbor_storage_budget", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"budget":{},"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","updated_by":"sample"}',
  });
  await client.volumeBackends.retrieveOrganizationHarborStorageBudget(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget",
  ]);
});

test("volume_backends.update_organization_harbor_storage_budget", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"budget":{},"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","updated_by":"sample"}',
  });
  await client.volumeBackends.updateOrganizationHarborStorageBudget(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    HarborStorageBudgetSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget",
  ]);
});

test("volume_backends.delete_organization_harbor_storage_budget", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.volumeBackends.deleteOrganizationHarborStorageBudget(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget",
  ]);
});

test("volume_backends.list_organization_storage_budgets", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"budgets":[{"budget":{},"harbor_id":"00000000-0000-0000-0000-000000000000","harbor_slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","updated_by":"sample"}]}',
  });
  await client.volumeBackends.listOrganizationStorageBudgets(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budgets",
  ]);
});

test("volume_backends.list_organization_storage_limits", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"backends":["sample"],"cells":[{"inert":false,"key":"sample","over_limit":true,"scope":"backend_product","status":"ok","unit":"sample"}],"harbors":[{"budget":{},"cells":[{"budget":-9007199254740993,"clipped":true,"effective":-9007199254740993,"key":"sample","over_limit":false,"scope":"total","status":"ok","usage":9007199254740993}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_slug":"sample"}],"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","products":["VirtualMachine"],"unplaced_gib":9007199254740993}',
  });
  await client.volumeBackends.listOrganizationStorageLimits(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-limits",
  ]);
});

test("volume_backends.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"catalogue":"Enforced","items":[{"access_modes":["ReadWriteOnce"],"display_name":"sample","id":"sample","is_default":false,"ready":false,"volume_modes":["Filesystem"]}]}',
  });
  await client.volumeBackends.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backends",
  ]);
});
