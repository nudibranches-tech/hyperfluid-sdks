// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("organization_features.list_org_features", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"features":[{"available":false,"enabled":false,"feature":"sapience_resources_enabled","requestable":true}]}',
  });
  await client.organizationFeatures.listOrgFeatures(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/features",
  ]);
});
