// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, AcknowledgeChangelogsRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("changelogs.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"entries":[{"acknowledged":false,"announce":false,"body_markdown":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","published_at":"2023-12-31T23:59:59.999-05:30","title":"sample","version":"sample"}]}',
  });
  await client.changelogs.list();
  assert.deepEqual(requests, ["GET /api/v1/changelogs"]);
});

test("changelogs.create_acknowledgement", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.changelogs.createAcknowledgement(
    AcknowledgeChangelogsRequestSerializer.parse(
      parseJson('{"entry_ids":["00000000-0000-0000-0000-000000000000"]}')
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/changelogs/acknowledgements"]);
});
