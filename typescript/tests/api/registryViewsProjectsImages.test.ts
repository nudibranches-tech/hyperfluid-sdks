// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("registry_views.projects.images.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.registryViews.projects.images.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "image"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image",
  ]);
});

test("registry_views.projects.images.delete_manifest", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.registryViews.projects.images.deleteManifest(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "image",
    "digest"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/manifests/digest",
  ]);
});

test("registry_views.projects.images.retrieve_scan", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"counts":{"critical":-123456789,"high":-2147483648,"low":2147483647,"medium":2147483647,"unknown":-2147483648},"created_at":"2024-03-15T10:30:45.123+02:00","digest":"sample","id":"00000000-0000-0000-0000-000000000000","registry_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","repository":"sample","status":"succeeded","trigger":"push","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.registryViews.projects.images.retrieveScan(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "image"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/scan",
  ]);
});

test("registry_views.projects.images.scan", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"counts":{"critical":-123456789,"high":-2147483648,"low":2147483647,"medium":2147483647,"unknown":-2147483648},"created_at":"2024-03-15T10:30:45.123+02:00","digest":"sample","id":"00000000-0000-0000-0000-000000000000","registry_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","repository":"sample","status":"succeeded","trigger":"push","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.registryViews.projects.images.scan(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "image"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/scan",
  ]);
});

test("registry_views.projects.images.list_tags", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"repository":"sample","tags":[{"digest":"sample","size_bytes":9007199254740993,"tag":"sample"}]}',
  });
  await client.registryViews.projects.images.listTags(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "image"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/tags",
  ]);
});
