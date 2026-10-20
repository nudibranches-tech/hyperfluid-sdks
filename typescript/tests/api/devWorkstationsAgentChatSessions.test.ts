// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateSessionRequestSerializer,
  PermissionReplyRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_agent_chat.sessions.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"sample","id":"sample","title":"sample"}]',
  });
  await client.devWorkstationsAgentChat.sessions.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions",
  ]);
});

test("dev_workstations_agent_chat.sessions.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"catalog_id":"sample","id":"sample"}',
  });
  await client.devWorkstationsAgentChat.sessions.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateSessionRequestSerializer.parse(parseJson('{"catalog_id":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions",
  ]);
});

test("dev_workstations_agent_chat.sessions.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.sessions.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid"
  );
  assert.deepEqual(requests, [
    "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid",
  ]);
});

test("dev_workstations_agent_chat.sessions.abort", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.sessions.abort(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid"
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/abort",
  ]);
});

test("dev_workstations_agent_chat.sessions.compact", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.sessions.compact(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid"
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/compact",
  ]);
});

test("dev_workstations_agent_chat.sessions.reply_permission", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.sessions.replyPermission(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid",
    "rid",
    PermissionReplyRequestSerializer.parse(parseJson('{"reply":"once"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/permissions/rid/reply",
  ]);
});
