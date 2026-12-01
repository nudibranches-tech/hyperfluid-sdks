// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  PatchManagedPostgresqlCrdRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("managed_postgre_sq_ls.managed_postgresqls.crd.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"enable_superuser_access":true,"engine":"sample","expose_to_internet":true,"has_backup":false,"has_backup_target":true,"has_pooler":false,"instances":2147483647,"platform_placed":false,"storage_size":"sample","version":"sample"}',
  });
  await client.managedPostgreSqLs.managedPostgresqls.crd.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("managed_postgre_sq_ls.managed_postgresqls.crd.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.managedPostgreSqLs.managedPostgresqls.crd.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("managed_postgre_sq_ls.managed_postgresqls.crd.update", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.managedPostgreSqLs.managedPostgresqls.crd.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchManagedPostgresqlCrdRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("managed_postgre_sq_ls.managed_postgresqls.crd.restart", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.managedPostgreSqLs.managedPostgresqls.crd.restart(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd/restart",
  ]);
});
