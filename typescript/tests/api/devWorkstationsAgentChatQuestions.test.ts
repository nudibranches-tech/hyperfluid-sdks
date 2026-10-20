// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, QuestionReplyRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_agent_chat.questions.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"id":"sample","questions":[{"custom":false,"header":"sample","multiple":true,"options":[{"description":"sample","label":"sample"}],"question":"sample"}],"session_id":"sample"}]',
  });
  await client.devWorkstationsAgentChat.questions.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions",
  ]);
});

test("dev_workstations_agent_chat.questions.reject", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.questions.reject(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "rid"
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reject",
  ]);
});

test("dev_workstations_agent_chat.questions.reply", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.questions.reply(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "rid",
    QuestionReplyRequestSerializer.parse(parseJson('{"answers":[["sample"]]}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reply",
  ]);
});
