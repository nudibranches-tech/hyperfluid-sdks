// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("changelogs.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"entries":[{"announce":false,"body_markdown":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","published_at":"2024-03-15T10:30:45.123+02:00","title":"sample","version":"sample"}]}',
  });
  await client.changelogs.list();
  assert.deepEqual(requests, ["GET /api/v1/changelogs"]);
});
