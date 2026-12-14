// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  SetSecretValueRequestSerializer,
  ConfirmRequestSerializer,
  PinRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.products.environments.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}]',
  });
  await client.yggdrasil.products.environments.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments",
  ]);
});

test("yggdrasil.products.environments.list_history", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"pin":{"action":"return","at":"2023-12-31T23:59:59.999-05:30","environment":"staging","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}}]',
  });
  await client.yggdrasil.products.environments.listHistory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/history",
  ]);
});

test("yggdrasil.products.environments.update_secret", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.yggdrasil.products.environments.updateSecret(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "staging",
    "resource_id",
    SetSecretValueRequestSerializer.parse(parseJson('{"value":"sample"}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/secrets/resource_id",
  ]);
});

test("yggdrasil.products.environments.data_delete", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}',
  });
  await client.yggdrasil.products.environments.dataDelete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "staging",
    ConfirmRequestSerializer.parse(parseJson('{"confirm":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/data/delete",
  ]);
});

test("yggdrasil.products.environments.decommission", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}',
  });
  await client.yggdrasil.products.environments.decommission(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "staging",
    ConfirmRequestSerializer.parse(parseJson('{"confirm":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/decommission",
  ]);
});

test("yggdrasil.products.environments.pin", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}',
  });
  await client.yggdrasil.products.environments.pin(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "staging",
    PinRequestSerializer.parse(
      parseJson('{"release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/staging/pin",
  ]);
});
