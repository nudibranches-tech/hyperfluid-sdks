// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateManagedPostgresqlBackupCrdRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("managed_postgresql_backups.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","method":"sample","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","origin":"scheduled","phase":"sample","slug":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.managedPostgresqlBackups.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-backups/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("managed_postgresql_backups.retrieve_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"cluster_name":"sample","method":"sample"}',
  });
  await client.managedPostgresqlBackups.retrieveCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-backups/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("managed_postgresql_backups.delete_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.managedPostgresqlBackups.deleteCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-backups/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("managed_postgresql_backups.list_organization_managed_postgresql_backups", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","method":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","origin":"scheduled","phase":"sample","slug":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.managedPostgresqlBackups.listOrganizationManagedPostgresqlBackups(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/backups",
  ]);
});

test("managed_postgresql_backups.create_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","method":"sample","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","origin":"scheduled","phase":"sample","slug":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.managedPostgresqlBackups.createCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateManagedPostgresqlBackupCrdRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/backups/crd",
  ]);
});
