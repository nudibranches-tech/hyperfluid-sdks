// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CreateHarborCrdRequestBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("harbors.crd.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"id":"00000000-0000-0000-0000-000000000000","name":"sample","namespace":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample"}',
  });
  await client.harbors.crd.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateHarborCrdRequestBodySerializer.parse(
      parseJson('{"name":"sample","slug":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/crd",
  ]);
});

test("harbors.crd.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.harbors.crd.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6", "harbor_slug");
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/crd/harbor_slug",
  ]);
});
