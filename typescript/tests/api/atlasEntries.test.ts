// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, AtlasSaveEntrySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("atlas.entries.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"expected_revision":9007199254740993,"kind":"progress","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_id":"00000000-0000-0000-0000-000000000000","revision":9007199254740993,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.atlas.entries.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AtlasSaveEntrySerializer.parse(
      parseJson('{"expected_revision":9007199254740993,"kind":"progress"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("atlas.entries.list_history", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"content":{"expected_revision":9007199254740993,"kind":"collection"},"created_at":"2023-12-31T23:59:59.999-05:30","revision":9007199254740993}]',
  });
  await client.atlas.entries.listHistory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6/history",
  ]);
});
