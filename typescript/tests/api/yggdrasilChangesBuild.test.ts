// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, BuildRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.changes.build.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: "{}",
  });
  await client.yggdrasil.changes.build.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    BuildRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/build",
  ]);
});

test("yggdrasil.changes.build.stream", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/event-stream",
    body: 'data: {"type":"steps","steps":["repository"]}\n\n',
  });
  for await (const event of await client.yggdrasil.changes.build.stream(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    BuildRequestSerializer.parse(parseJson("{}"))
  )) {
    void event;
  }
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/build/stream",
  ]);
});
