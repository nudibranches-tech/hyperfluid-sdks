// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("newsletter.retrieve_unsubscribe", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/plain",
    body: "sample",
  });
  await client.newsletter.retrieveUnsubscribe("token");
  assert.deepEqual(requests, ["GET /api/v1/newsletter/unsubscribe/token"]);
});

test("newsletter.update_unsubscribe", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/plain",
    body: "sample",
  });
  await client.newsletter.updateUnsubscribe("token");
  assert.deepEqual(requests, ["POST /api/v1/newsletter/unsubscribe/token"]);
});
