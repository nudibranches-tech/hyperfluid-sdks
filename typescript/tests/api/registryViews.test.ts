// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("registry_views.retrieve_organization_harbor_registry_catalog", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"repositories":[{"harbor":"sample","image":"sample","project":"sample","repository":"sample"}]}',
  });
  await client.registryViews.retrieveOrganizationHarborRegistryCatalog(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/catalog",
  ]);
});

test("registry_views.retrieve_organization_harbor_registry", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"schedule":"sample","suspended":true}',
  });
  await client.registryViews.retrieveOrganizationHarborRegistry(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/gc",
  ]);
});

test("registry_views.registry_organization_harbor", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.registryViews.registryOrganizationHarbor(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/gc",
  ]);
});

test("registry_views.delete_organization_harbor_registry_project_image", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.registryViews.deleteOrganizationHarborRegistryProjectImage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "image"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image",
  ]);
});

test("registry_views.delete_organization_harbor_registry_project_image_manifest", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.registryViews.deleteOrganizationHarborRegistryProjectImageManifest(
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

test("registry_views.retrieve_organization_harbor_registry_project_image_scan", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"counts":{"critical":-123456789,"high":-2147483648,"low":2147483647,"medium":2147483647,"unknown":-2147483648},"created_at":"2024-03-15T10:30:45.123+02:00","digest":"sample","id":"00000000-0000-0000-0000-000000000000","registry_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","repository":"sample","status":"succeeded","trigger":"push","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.registryViews.retrieveOrganizationHarborRegistryProjectImageScan(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "image"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/scan",
  ]);
});

test("registry_views.scan_organization_harbor_registry_project_image", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"counts":{"critical":-123456789,"high":-2147483648,"low":2147483647,"medium":2147483647,"unknown":-2147483648},"created_at":"2024-03-15T10:30:45.123+02:00","digest":"sample","id":"00000000-0000-0000-0000-000000000000","registry_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","repository":"sample","status":"succeeded","trigger":"push","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.registryViews.scanOrganizationHarborRegistryProjectImage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "image"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/scan",
  ]);
});

test("registry_views.list_organization_harbor_registry_project_image_tags", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"repository":"sample","tags":[{"digest":"sample","size_bytes":9007199254740993,"tag":"sample"}]}',
  });
  await client.registryViews.listOrganizationHarborRegistryProjectImageTags(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "image"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/tags",
  ]);
});

test("registry_views.retrieve_organization_harbor_registry_usage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approximate_size_bytes":-9007199254740993,"byte_usage_pending":true,"projects":[{"approximate_size_bytes":9007199254740993,"project":"sample","repository_count":9007199254740993,"tag_count":-9007199254740993}],"repository_count":-9007199254740993,"tag_count":9007199254740993}',
  });
  await client.registryViews.retrieveOrganizationHarborRegistryUsage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/usage",
  ]);
});
