// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateVolumeBackupRequestSerializer,
  CreateVolumeRestoreRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("volume_backups.list_organization_harbor_volume_backup_coverage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"claim_name":"sample","consecutive_failures":-2147483648,"in_flight":false,"point_count":-2147483648,"source_kind":"ContainerApp","source_name":"sample","workspace":false}]',
  });
  await client.volumeBackups.listOrganizationHarborVolumeBackupCoverage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backup-coverage",
  ]);
});

test("volume_backups.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"claim_name":"sample","in_flight":false,"name":"sample","origin":"Final","source_kind":"DevWorkstation","source_name":"sample","workspace":false}]',
  });
  await client.volumeBackups.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups",
  ]);
});

test("volume_backups.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"claim_name":"sample","in_flight":false,"name":"sample","origin":"Final","source_kind":"DevWorkstation","source_name":"sample","workspace":false}',
  });
  await client.volumeBackups.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateVolumeBackupRequestSerializer.parse(parseJson('{"claim_name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups",
  ]);
});

test("volume_backups.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"claim_name":"sample","in_flight":false,"name":"sample","origin":"Final","source_kind":"DevWorkstation","source_name":"sample","workspace":false}',
  });
  await client.volumeBackups.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups/name",
  ]);
});

test("volume_backups.list_organization_harbor_volume_restores", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"backup_name":"sample","claim_name":"sample","consumer_kind":"ContainerApp","consumer_name":"sample","hold_retained":true,"in_flight":false,"mode":"InPlace","name":"sample","workspace":true}]',
  });
  await client.volumeBackups.listOrganizationHarborVolumeRestores(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores",
  ]);
});

test("volume_backups.create_organization_harbor_volume_restore", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"backup_name":"sample","claim_name":"sample","consumer_kind":"ContainerApp","consumer_name":"sample","hold_retained":true,"in_flight":false,"mode":"InPlace","name":"sample","workspace":true}',
  });
  await client.volumeBackups.createOrganizationHarborVolumeRestore(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateVolumeRestoreRequestSerializer.parse(
      parseJson(
        '{"backup_name":"sample","consumer_kind":"DevWorkstation","consumer_name":"sample","mode":"NewClaim"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores",
  ]);
});

test("volume_backups.retrieve_organization_harbor_volume_restore", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"backup_name":"sample","claim_name":"sample","consumer_kind":"ContainerApp","consumer_name":"sample","hold_retained":true,"in_flight":false,"mode":"InPlace","name":"sample","workspace":true}',
  });
  await client.volumeBackups.retrieveOrganizationHarborVolumeRestore(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores/name",
  ]);
});

test("volume_backups.delete_organization_harbor_volume_restore", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.volumeBackups.deleteOrganizationHarborVolumeRestore(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores/name",
  ]);
});
