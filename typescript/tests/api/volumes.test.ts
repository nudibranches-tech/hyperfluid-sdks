// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateVolumeCrdRequestBodySerializer,
  PatchVolumeCrdRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("volumes.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"conditions":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"Provisioning","size_gib":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.volumes.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes",
  ]);
});

test("volumes.create_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"conditions":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"Lost","size_gib":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.volumes.createCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateVolumeCrdRequestBodySerializer.parse(
      parseJson('{"name":"sample","size_gib":-2147483648}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/crd",
  ]);
});

test("volumes.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"conditions":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"Lost","size_gib":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.volumes.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("volumes.delete_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.volumes.deleteCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("volumes.update_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"conditions":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"Lost","size_gib":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.volumes.updateCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchVolumeCrdRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});
