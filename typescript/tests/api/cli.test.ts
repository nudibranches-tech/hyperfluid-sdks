// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("cli.retrieve_version", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"version":"sample"}',
  });
  await client.cli.retrieveVersion();
  assert.deepEqual(requests, ["GET /api/v1/cli/version"]);
});
