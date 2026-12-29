// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateRegistryProxyRequestBodySerializer,
  PatchRegistryProxyRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("registry_views.proxies.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"proxies":[{"name":"sample","ready":false,"remote_url":"sample"}]}',
  });
  await client.registryViews.proxies.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/proxies",
  ]);
});

test("registry_views.proxies.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"name":"sample","ready":false,"remote_url":"sample"}',
  });
  await client.registryViews.proxies.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateRegistryProxyRequestBodySerializer.parse(
      parseJson('{"name":"sample","remote_url":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/proxies",
  ]);
});

test("registry_views.proxies.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.registryViews.proxies.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "upstream"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/proxies/upstream",
  ]);
});

test("registry_views.proxies.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"name":"sample","ready":false,"remote_url":"sample"}',
  });
  await client.registryViews.proxies.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "upstream",
    PatchRegistryProxyRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/proxies/upstream",
  ]);
});

test("registry_views.proxies.list_images", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"images":[{"digest":"sample","first_synced_at":"2023-12-31T23:59:59.999-05:30","last_synced_at":"2024-03-15T10:30:45.123+02:00","pull_reference":"sample","repository":"sample","source":"sample","upstream_reference":"sample"}]}',
  });
  await client.registryViews.proxies.listImages(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "upstream"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/proxies/upstream/images",
  ]);
});
