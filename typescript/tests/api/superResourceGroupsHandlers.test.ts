// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdateDataDockResourceGroupsRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("super_resource_groups_handlers.list_data_dock_resource_groups", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"catch_all_group":"sample"}',
  });
  await client.superResourceGroupsHandlers.listDataDockResourceGroups(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-groups",
  ]);
});

test("super_resource_groups_handlers.update_data_dock_resource_groups", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.superResourceGroupsHandlers.updateDataDockResourceGroups(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateDataDockResourceGroupsRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-groups",
  ]);
});
