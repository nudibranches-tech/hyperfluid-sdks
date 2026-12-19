// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  FileCodeAccessAskRequestSerializer,
  AcknowledgeCodeAccessAsksRequestSerializer,
  ApproveCodeAccessAskRequestSerializer,
  DenyCodeAccessAskRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("code.sessions.access_asks.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2024-03-15T10:30:45.123+02:00","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","permission":"sample","reason":"sample","session_id":"00000000-0000-0000-0000-000000000000","state":"granted"}]',
  });
  await client.code.sessions.accessAsks.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/access-asks",
  ]);
});

test("code.sessions.access_asks.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2024-03-15T10:30:45.123+02:00","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","permission":"sample","reason":"sample","session_id":"00000000-0000-0000-0000-000000000000","state":"granted"}]',
  });
  await client.code.sessions.accessAsks.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    FileCodeAccessAskRequestSerializer.parse(
      parseJson('{"permissions":[{"permission":"sample"}],"reason":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/access-asks",
  ]);
});

test("code.sessions.access_asks.acknowledge", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.code.sessions.accessAsks.acknowledge(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AcknowledgeCodeAccessAsksRequestSerializer.parse(
      parseJson('{"resume_ids":["00000000-0000-0000-0000-000000000000"]}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/access-asks/acknowledge",
  ]);
});

test("code.sessions.access_asks.approve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","permission":"sample","reason":"sample","session_id":"00000000-0000-0000-0000-000000000000","state":"granted"}',
  });
  await client.code.sessions.accessAsks.approve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ApproveCodeAccessAskRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/access-asks/3fa85f64-5717-4562-b3fc-2c963f66afa6/approve",
  ]);
});

test("code.sessions.access_asks.deny", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","permission":"sample","reason":"sample","session_id":"00000000-0000-0000-0000-000000000000","state":"granted"}',
  });
  await client.code.sessions.accessAsks.deny(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DenyCodeAccessAskRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/access-asks/3fa85f64-5717-4562-b3fc-2c963f66afa6/deny",
  ]);
});
