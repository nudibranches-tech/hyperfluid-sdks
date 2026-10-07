// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("s3_sessions.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access_key_id":"sample","endpoint":"sample","internal_endpoint":"sample","region":"sample","secret_access_key":"sample","session_token":"sample","tenant":"sample"}',
  });
  await client.s3Sessions.create("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-sessions",
  ]);
});
