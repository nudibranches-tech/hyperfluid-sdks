// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  AbortManagedPostgresqlImportUploadRequestBodySerializer,
  CompleteManagedPostgresqlImportUploadRequestBodySerializer,
  CreateManagedPostgresqlImportCrdRequestBodySerializer,
  PrepareManagedPostgresqlImportUploadRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("managed_postgresql_imports.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_name":"sample","compression":"none","created_at":"2024-03-15T10:30:45.123+02:00","db_username":"sample","file_name":"sample","format":"tar","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","name":"sample","object_key":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"Restoring","size_bytes":9007199254740993,"slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.managedPostgresqlImports.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("managed_postgresql_imports.retrieve_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_name":"sample","cluster_name":"sample","compression":"none","conditions":[{"message":"sample","reason":"sample","status":"sample","type":"sample"}],"file_name":"sample","format":"tar","object_key":"sample","size_bytes":-9007199254740993,"user_name":"sample"}',
  });
  await client.managedPostgresqlImports.retrieveCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("managed_postgresql_imports.delete_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.managedPostgresqlImports.deleteCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("managed_postgresql_imports.list_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"containers":[{"container":"sample","lines":["sample"]}]}',
  });
  await client.managedPostgresqlImports.listLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("managed_postgresql_imports.list_organization_managed_postgresql_imports", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"bucket_name":"sample","compression":"gzip","created_at":"2024-03-15T10:30:45.123+02:00","db_username":"sample","file_name":"sample","format":"plain","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","name":"sample","object_key":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"Deleting","size_bytes":-9007199254740993,"slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.managedPostgresqlImports.listOrganizationManagedPostgresqlImports(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports",
  ]);
});

test("managed_postgresql_imports.imports_abort_multipart_organization_managed_postgresql", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.managedPostgresqlImports.importsAbortMultipartOrganizationManagedPostgresql(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AbortManagedPostgresqlImportUploadRequestBodySerializer.parse(
      parseJson('{"bucket_name":"sample","object_key":"sample","upload_id":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/abort-multipart",
  ]);
});

test("managed_postgresql_imports.complete_upload", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.managedPostgresqlImports.completeUpload(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CompleteManagedPostgresqlImportUploadRequestBodySerializer.parse(
      parseJson(
        '{"bucket_name":"sample","object_key":"sample","parts":[{"e_tag":"sample","part_number":-2147483648}],"upload_id":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/complete-multipart",
  ]);
});

test("managed_postgresql_imports.create_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_name":"sample","compression":"none","created_at":"2024-03-15T10:30:45.123+02:00","db_username":"sample","file_name":"sample","format":"tar","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","name":"sample","object_key":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"Restoring","size_bytes":9007199254740993,"slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.managedPostgresqlImports.createCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateManagedPostgresqlImportCrdRequestBodySerializer.parse(
      parseJson(
        '{"bucket_name":"sample","format":"custom","managed_postgresql_user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_key":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/crd",
  ]);
});

test("managed_postgresql_imports.imports_prepare_upload_organization_managed_postgresql", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_name":"sample","expires_at":"2024-03-15T10:30:45.123+02:00","file_name":"sample","object_key":"sample","upload":{"upload_type":"simple","upload_url":"sample"}}',
  });
  await client.managedPostgresqlImports.importsPrepareUploadOrganizationManagedPostgresql(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PrepareManagedPostgresqlImportUploadRequestBodySerializer.parse(
      parseJson(
        '{"bucket_name":"sample","file_name":"sample","size_bytes":-9007199254740993}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/prepare-upload",
  ]);
});
