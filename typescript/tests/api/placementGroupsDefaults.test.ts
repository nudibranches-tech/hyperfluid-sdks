// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, SetPlacementDefaultRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("placement_groups.defaults.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"editable":false,"effective":true,"group":"sample","product":"VirtualMachine","shared_pool":true}]}',
  });
  await client.placementGroups.defaults.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups/defaults",
  ]);
});

test("placement_groups.defaults.update", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.placementGroups.defaults.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetPlacementDefaultRequestSerializer.parse(
      parseJson('{"product":"ManagedPostgreSQL"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups/defaults",
  ]);
});
