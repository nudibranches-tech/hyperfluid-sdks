// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("yggdrasil.products.code.retrieve_tree", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"files":[{"path":"sample","size":-9007199254740993}],"rev":"sample","root":"sample","sha":"sample"}',
  });
  await client.yggdrasil.products.code.retrieveTree(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/tree",
  ]);
});
