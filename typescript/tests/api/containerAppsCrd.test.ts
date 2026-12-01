// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  PatchContainerAppCrdRequestBodySerializer,
  CreateContainerAppCrdRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("container_apps.crd.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_refs":[{"bucket_name":"sample","env_var_name":"sample","field":"bucket"}],"custom_domains":[{"fqdn":"sample","tls_mode":"sample"}],"enabled":true,"env":[{"name":"sample","value":"sample"}],"expose_to_internet":false,"file_mounts":[{"mount_path":"sample","source":{"type":"Inline","content":"sample"}}],"image_pull_secrets":["sample"],"image_repository":"sample","image_tag":"sample","persistence":[{"access":"perReplica","mount_path":"sample","name":"sample","size":"sample"}],"ports":[{"container_port":2147483647,"primary":true,"protocol":"SCTP"}],"replicas":-2147483648,"resource_mode":"advisory","resource_version":"sample","secret_refs":[{"env_var_name":"sample","secret_name":"sample"}],"tag_is_floating":true}',
  });
  await client.containerApps.crd.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("container_apps.crd.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.containerApps.crd.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("container_apps.crd.update", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.containerApps.crd.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchContainerAppCrdRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("container_apps.crd.restart", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.containerApps.crd.restart(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd/restart",
  ]);
});

test("container_apps.crd.create", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.containerApps.crd.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateContainerAppCrdRequestBodySerializer.parse(
      parseJson('{"enabled":true,"name":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/crd",
  ]);
});
