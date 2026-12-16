// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, ApplyStyleSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.products.style.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"theme_modified":true}',
  });
  await client.yggdrasil.products.style.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/style",
  ]);
});

test("yggdrasil.products.style.apply", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"change":{"id":"00000000-0000-0000-0000-000000000000","number":-123456789},"created":false,"ui_upgraded":true,"version":-2147483648}',
  });
  await client.yggdrasil.products.style.apply(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ApplyStyleSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/style/apply",
  ]);
});
