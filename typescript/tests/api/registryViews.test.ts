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

test("registry_views.retrieve_organization_harbor_registry_usage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approximate_size_bytes":-9007199254740993,"byte_usage_pending":true,"projects":[{"approximate_size_bytes":-9007199254740993,"project":"sample","repository_count":9007199254740993,"tag_count":9007199254740993}],"repository_count":-9007199254740993,"tag_count":-9007199254740993}',
  });
  await client.registryViews.retrieveOrganizationHarborRegistryUsage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/usage",
  ]);
});
