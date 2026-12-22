// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, SetLlmAsyncRetentionBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("deferred_inference.list_organization_sapience_async_counts", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"batches":-9007199254740993,"files":9007199254740993,"requests":-9007199254740993}',
  });
  await client.deferredInference.listOrganizationSapienceAsyncCounts(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-counts",
  ]);
});

test("deferred_inference.retrieve_organization_sapience_async_retention", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"default_hours":123456789,"hours":-2147483648,"max_hours":123456789,"min_hours":-2147483648,"source":"organization"}',
  });
  await client.deferredInference.retrieveOrganizationSapienceAsyncRetention(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-retention",
  ]);
});

test("deferred_inference.update_organization_sapience_async_retention", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"default_hours":123456789,"hours":-2147483648,"max_hours":123456789,"min_hours":-2147483648,"source":"organization"}',
  });
  await client.deferredInference.updateOrganizationSapienceAsyncRetention(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetLlmAsyncRetentionBodySerializer.parse(parseJson('{"hours":-2147483648}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-retention",
  ]);
});

test("deferred_inference.retrieve_organization_sapience_async_usage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"active_jobs":-9007199254740993,"limits":{"max_batch_lines":-123456789,"max_completion_window_hours":-123456789,"max_file_bytes":-9007199254740993,"max_queued_items_per_org":123456789,"max_stored_bytes_per_org":9007199254740993,"metadata_retention_days":123456789,"per_org_in_flight":123456789},"queued_items":-9007199254740993,"queued_items_limit":9007199254740993,"retention_hours_default":-2147483648,"stored_bytes":9007199254740993,"stored_bytes_limit":-9007199254740993}',
  });
  await client.deferredInference.retrieveOrganizationSapienceAsyncUsage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-usage",
  ]);
});
