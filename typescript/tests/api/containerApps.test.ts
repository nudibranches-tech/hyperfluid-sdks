// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  TestOciLoginRequestBodySerializer,
  PatchContainerAppRequestBodySerializer,
  TestImagePullRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("container_apps.list_caas_resource_tiers", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"tiers":[{"bonus_cpu_millis":-9007199254740993,"cpu_limit_millis":-9007199254740993,"cpu_request_millis":9007199254740993,"entitlement_cpu_millis":9007199254740993,"memory":"sample","tier":"nano"}]}',
  });
  await client.containerApps.listCaasResourceTiers();
  assert.deepEqual(requests, ["GET /api/v1/caas/resource-tiers"]);
});

test("container_apps.test_oci_login", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ok":true}',
  });
  await client.containerApps.testOciLogin(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    TestOciLoginRequestBodySerializer.parse(
      parseJson('{"password":"sample","registry_url":"sample","username":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/test-oci-login",
  ]);
});

test("container_apps.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","desired_replicas":-2147483648,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ram_mib":-123456789,"replicas":-2147483648,"slug":"sample","storage_gib":123456789,"tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","updated_ready_replicas":-123456789,"updated_replicas":2147483647,"vcpu_millis":123456789}',
  });
  await client.containerApps.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("container_apps.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","desired_replicas":-2147483648,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ram_mib":-123456789,"replicas":-2147483648,"slug":"sample","storage_gib":123456789,"tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","updated_ready_replicas":-123456789,"updated_replicas":2147483647,"vcpu_millis":123456789}',
  });
  await client.containerApps.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchContainerAppRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("container_apps.list_logs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/event-stream",
    body: "data: sample\n\n",
  });
  for await (const event of await client.containerApps.listLogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  )) {
    void event;
  }
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs",
  ]);
});

test("container_apps.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"available_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","desired_replicas":-2147483648,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ram_mib":-123456789,"replicas":-2147483648,"slug":"sample","storage_gib":123456789,"tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","updated_ready_replicas":-123456789,"updated_replicas":2147483647,"vcpu_millis":123456789}]',
  });
  await client.containerApps.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps",
  ]);
});

test("container_apps.test_image_pull", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ok":true}',
  });
  await client.containerApps.testImagePull(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    TestImagePullRequestBodySerializer.parse(
      parseJson('{"image_repository":"sample","image_tag":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/test-image-pull",
  ]);
});

test("container_apps.list_org_harbor_external_networks", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"external_networks":[{"destinations":[{"cidr":"sample","description":"sample","name":"sample","ports":[{"port":-2147483648,"protocol":"sample"}]}],"name":"sample","ready":false,"subnet":"sample"}]}',
  });
  await client.containerApps.listOrgHarborExternalNetworks(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/external-networks",
  ]);
});
