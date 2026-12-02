// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, ApplyManifestsRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("manifests.apply", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"results":[{"index":-9007199254740993,"outcome":"refused"}]}',
  });
  await client.manifests.apply(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ApplyManifestsRequestSerializer.parse(parseJson('{"documents":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/manifests/apply",
  ]);
});
