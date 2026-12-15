// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CatalogSettingsSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.settings.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"preset":"organisation"}',
  });
  await client.yggdrasil.settings.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/settings",
  ]);
});

test("yggdrasil.settings.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"preset":"organisation"}',
  });
  await client.yggdrasil.settings.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CatalogSettingsSerializer.parse(parseJson('{"preset":"organisation"}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/settings",
  ]);
});

test("yggdrasil.settings.list_history", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"at":"2023-12-31T23:59:59.999-05:30","changes":[{"field":"sample"}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","recovered":false}]',
  });
  await client.yggdrasil.settings.listHistory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/settings/history",
  ]);
});
