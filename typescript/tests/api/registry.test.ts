// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("registry.retrieve_token", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access_token":"sample","expires_in":9007199254740993,"issued_at":"sample","token":"sample"}',
  });
  await client.registry.retrieveToken();
  assert.deepEqual(requests, ["GET /registry/token"]);
});
