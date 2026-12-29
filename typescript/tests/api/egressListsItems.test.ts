// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, AddEgressItemRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("egress.lists.items.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"refused"}',
  });
  await client.egress.lists.items.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "list_name",
    AddEgressItemRequestSerializer.parse(parseJson('{"rule":{}}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name/items",
  ]);
});

test("egress.lists.items.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.egress.lists.items.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "list_name",
    "item_key"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name/items/item_key",
  ]);
});
