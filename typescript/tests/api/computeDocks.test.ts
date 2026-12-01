// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  SignComputeDockSshKeyRequestSerializer,
  PatchComputeDockCrdRequestBodySerializer,
  CreateComputeDockCrdRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("compute_docks.ssh_sign", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"certificate":"sample","principal":"sample","ttl_seconds":-2147483648}',
  });
  await client.computeDocks.sshSign(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SignComputeDockSshKeyRequestSerializer.parse(parseJson('{"public_key":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/compute-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/ssh/sign",
  ]);
});

test("compute_docks.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.computeDocks.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/compute-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("compute_docks.retrieve_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"accounting_enabled":false,"auto_suspend_enabled":true,"enabled":false,"engine":"sample","home_size":"sample","login_enabled":false,"login_replicas":2147483647,"partitions":[{"cpu":"sample","default":true,"memory":"sample","name":"sample","node_max":123456789,"node_min":-2147483648}],"rest_api_enabled":true,"rest_api_replicas":-2147483648,"volume_backup_enabled":false}',
  });
  await client.computeDocks.retrieveCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/compute-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("compute_docks.delete_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.computeDocks.deleteCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/compute-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("compute_docks.update_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"orphaned_partitions":["sample"]}',
  });
  await client.computeDocks.updateCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchComputeDockCrdRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/compute-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("compute_docks.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.computeDocks.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/compute-docks",
  ]);
});

test("compute_docks.create_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.computeDocks.createCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateComputeDockCrdRequestBodySerializer.parse(
      parseJson('{"name":"sample","partitions":[{"name":"sample"}]}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/compute-docks/crd",
  ]);
});
