// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, PostMessageRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_agent_chat.sessions.messages.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"completed":false,"content":"sample","created_at":"sample","id":"sample","parts":[{"kind":"text","text":"sample"}],"role":"assistant","session_id":"sample"}]',
  });
  await client.devWorkstationsAgentChat.sessions.messages.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages",
  ]);
});

test("dev_workstations_agent_chat.sessions.messages.create", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.sessions.messages.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid",
    PostMessageRequestSerializer.parse(parseJson('{"content":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages",
  ]);
});

test("dev_workstations_agent_chat.sessions.messages.retrieve_part_content", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/octet-stream",
    body: "sample",
  });
  assert.equal(
    await (
      await client.devWorkstationsAgentChat.sessions.messages.retrievePartContent(
        "3fa85f64-5717-4562-b3fc-2c963f66afa6",
        "sid",
        "mid",
        "pid"
      )
    ).text(),
    "sample"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages/mid/parts/pid/content",
  ]);
});
