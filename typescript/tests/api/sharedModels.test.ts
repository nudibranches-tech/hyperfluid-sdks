// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("shared_models.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"cpu":"sample","gpu":-2147483648,"kind":"sample","memory":"sample","model_type":"sample","name":"sample","phase":"sample","runtime":"sample"}]',
  });
  await client.sharedModels.list();
  assert.deepEqual(requests, ["GET /api/v1/shared-models"]);
});

test("shared_models.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"cpu":"sample","gpu":-2147483648,"kind":"sample","memory":"sample","model_type":"sample","name":"sample","phase":"sample","runtime":"sample"}',
  });
  await client.sharedModels.retrieve("name");
  assert.deepEqual(requests, ["GET /api/v1/shared-models/name"]);
});
