// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, TagRewriteRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("tags.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"tags":[{"kinds":[{"count":-9007199254740993,"kind":"virtual_machine"}],"tag":"sample","total":9007199254740993}],"truncated":true}',
  });
  await client.tags.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags",
  ]);
});

test("tags.list_resources", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"id":"sample","kind":"saved_query","name":"sample","scheduled":true,"tags":["sample"]}]}',
  });
  await client.tags.listResources("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags/resources",
  ]);
});

test("tags.rewrite", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"dry_run":false,"skipped":[{"count":-9007199254740993,"kind":"airflow"}],"updated":[{"count":9007199254740993,"kind":"backup_target"}]}',
  });
  await client.tags.rewrite(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    TagRewriteRequestSerializer.parse(parseJson('{"action":"merge","from":["sample"]}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags/rewrite",
  ]);
});
