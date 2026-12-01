// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("placement_groups.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"choice_allowed":false,"items":[{"id":"sample","is_default":false,"machine_count":2147483647,"shared_pool":false,"zone_count":-123456789}],"spread":"Required"}',
  });
  await client.placementGroups.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups",
  ]);
});
