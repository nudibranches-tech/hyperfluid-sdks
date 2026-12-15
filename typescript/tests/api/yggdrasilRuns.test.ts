// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, RetryRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.runs.retry", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attempt":-2147483648,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","nothing_to_change":false,"owner_id":"00000000-0000-0000-0000-000000000000","rebased_over":-123456789,"status":"taken_over","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":9007199254740993,"tokens_out":-9007199254740993}',
  });
  await client.yggdrasil.runs.retry(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    RetryRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry",
  ]);
});

test("yggdrasil.runs.stop", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attempt":-2147483648,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","nothing_to_change":false,"owner_id":"00000000-0000-0000-0000-000000000000","rebased_over":-123456789,"status":"taken_over","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":9007199254740993,"tokens_out":-9007199254740993}',
  });
  await client.yggdrasil.runs.stop(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/stop",
  ]);
});

test("yggdrasil.runs.retrieve_timeline", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","run_id":"00000000-0000-0000-0000-000000000000","stages":[{"at":"2024-03-15T10:30:45.123+02:00","status":"queued"}],"status":"starting","usage":{"tokens_in":9007199254740993,"tokens_out":9007199254740993}}',
  });
  await client.yggdrasil.runs.retrieveTimeline(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/timeline",
  ]);
});

test("yggdrasil.runs.retrieve_transcript", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bytes":-2147483648,"complete":true,"messages":[{"completed":false,"content":"sample","created_at":"sample","id":"sample","parts":[{"kind":"text","text":"sample"}],"role":"assistant","session_id":"sample"}],"parts":[{"kind":"message","role":"prompt","text":"sample"}],"run_id":"00000000-0000-0000-0000-000000000000","shape":"parts"}',
  });
  await client.yggdrasil.runs.retrieveTranscript(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/transcript",
  ]);
});
