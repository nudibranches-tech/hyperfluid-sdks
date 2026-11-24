// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  PatchBackupTargetCrdRequestBodySerializer,
  CreateBackupTargetCrdRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("backup_targets.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","destination_path":"sample","endpoint_url":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","insecure":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","retention_days":-2147483648,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.backupTargets.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("backup_targets.retrieve_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access_key_secret_name":"sample","destination_path":"sample","endpoint_url":"sample","retention_days":123456789,"secret_access_key_secret_name":"sample"}',
  });
  await client.backupTargets.retrieveCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("backup_targets.delete_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.backupTargets.deleteCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("backup_targets.update_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.backupTargets.updateCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchBackupTargetCrdRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("backup_targets.list_volume_points", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"restorable_points":-2147483648}',
  });
  await client.backupTargets.listVolumePoints(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-points",
  ]);
});

test("backup_targets.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","destination_path":"sample","endpoint_url":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","insecure":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","retention_days":-2147483648,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}]',
  });
  await client.backupTargets.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets",
  ]);
});

test("backup_targets.create_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","destination_path":"sample","endpoint_url":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","insecure":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","retention_days":-2147483648,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.backupTargets.createCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateBackupTargetCrdRequestBodySerializer.parse(
      parseJson('{"name":"sample","source":{"mode":"internal","bucket_name":"sample"}}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/crd",
  ]);
});
