// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateAppInstanceCrdRequestBodySerializer,
  PatchAppInstanceRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("app_instances.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"components":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"phase":"sample","slug":"sample","tags":["sample"],"template_name":"sample","template_version":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.appInstances.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances",
  ]);
});

test("app_instances.create_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"components":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"phase":"sample","slug":"sample","tags":["sample"],"template_name":"sample","template_version":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.appInstances.createCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateAppInstanceCrdRequestBodySerializer.parse(
      parseJson('{"slug":"sample","template_name":"sample","template_version":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances/crd",
  ]);
});

test("app_instances.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"components":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"phase":"sample","slug":"sample","tags":["sample"],"template_name":"sample","template_version":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.appInstances.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "slug"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances/slug",
  ]);
});

test("app_instances.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"components":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"phase":"sample","slug":"sample","tags":["sample"],"template_name":"sample","template_version":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.appInstances.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "slug",
    PatchAppInstanceRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances/slug",
  ]);
});

test("app_instances.delete_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.appInstances.deleteCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "slug"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances/slug/crd",
  ]);
});
