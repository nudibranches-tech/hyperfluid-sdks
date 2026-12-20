// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("deferred_inference.retrieve_organization_sapience_async_usage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"active_jobs":-9007199254740993,"queued_items":9007199254740993,"queued_items_limit":-9007199254740993,"retention_hours_default":123456789,"stored_bytes":-9007199254740993,"stored_bytes_limit":9007199254740993}',
  });
  await client.deferredInference.retrieveOrganizationSapienceAsyncUsage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-usage",
  ]);
});
