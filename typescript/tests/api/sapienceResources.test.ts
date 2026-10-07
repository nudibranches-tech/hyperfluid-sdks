// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("sapience_resources.list_organization_sapience_gpu_resources", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"nodes":[{"allocatable":-123456789,"allocated":-2147483648,"capacity":2147483647,"consumers":[{"gpu_count":123456789,"redacted":true}],"free":-2147483648,"gpu_resource_key":"sample","node_name":"sample","schedulable":false,"taints":["sample"]}],"summary":{"allocated":-123456789,"free":-123456789,"node_count":-123456789,"product_models":["sample"],"schedulable_count":2147483647,"total":123456789}}',
  });
  await client.sapienceResources.listOrganizationSapienceGpuResources(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/gpu-resources",
  ]);
});
