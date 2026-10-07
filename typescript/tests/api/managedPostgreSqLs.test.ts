// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateManagedPostgresqlCrdRequestBodySerializer,
  PatchManagedPostgresqlCrdRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("managed_postgre_sq_ls.list_organization_harbor_managed_postgresqls", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"backup_policy":"sample","backup_schedule_suspend":true,"configuration":"sample","created_at":"2024-03-15T10:30:45.123+02:00","database_name":"sample","engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","instances":-123456789,"name":"sample","node_tier":"sample","organization_id":"00000000-0000-0000-0000-000000000000","ready_instances":-123456789,"slug":"sample","storage_size":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","version":"sample"}]',
  });
  await client.managedPostgreSqLs.listOrganizationHarborManagedPostgresqls(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls",
  ]);
});

test("managed_postgre_sq_ls.create_managed_postgresql_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"backup_policy":"sample","backup_schedule_suspend":true,"configuration":"sample","created_at":"2024-03-15T10:30:45.123+02:00","database_name":"sample","engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","instances":-123456789,"name":"sample","node_tier":"sample","organization_id":"00000000-0000-0000-0000-000000000000","ready_instances":-123456789,"slug":"sample","storage_size":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","version":"sample"}',
  });
  await client.managedPostgreSqLs.createManagedPostgresqlCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateManagedPostgresqlCrdRequestBodySerializer.parse(
      parseJson('{"database_name":"sample","name":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/crd",
  ]);
});

test("managed_postgre_sq_ls.retrieve_organization_managed_postgresql", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"backup_policy":"sample","backup_schedule_suspend":true,"configuration":"sample","created_at":"2024-03-15T10:30:45.123+02:00","database_name":"sample","engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","instances":-123456789,"name":"sample","node_tier":"sample","organization_id":"00000000-0000-0000-0000-000000000000","ready_instances":-123456789,"slug":"sample","storage_size":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","version":"sample"}',
  });
  await client.managedPostgreSqLs.retrieveOrganizationManagedPostgresql(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("managed_postgre_sq_ls.retrieve_organization_managed_postgresql_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"enable_superuser_access":false,"engine":"sample","expose_to_internet":false,"has_backup":true,"has_pooler":false,"instances":2147483647,"storage_size":"sample","version":"sample"}',
  });
  await client.managedPostgreSqLs.retrieveOrganizationManagedPostgresqlCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("managed_postgre_sq_ls.delete_organization_managed_postgresql_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.managedPostgreSqLs.deleteOrganizationManagedPostgresqlCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("managed_postgre_sq_ls.update_organization_managed_postgresql_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.managedPostgreSqLs.updateOrganizationManagedPostgresqlCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchManagedPostgresqlCrdRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("managed_postgre_sq_ls.list_organization_managed_postgresql_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/event-stream",
    body: "data: sample\n\n",
  });
  for await (const event of await client.managedPostgreSqLs.listOrganizationManagedPostgresqlLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  )) {
    void event;
  }
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});
