// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, AiAgentWidgetConfigSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("ai_agents.widget.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}',
  });
  await client.aiAgents.widget.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget",
  ]);
});

test("ai_agents.widget.enable", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}',
  });
  await client.aiAgents.widget.enable(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AiAgentWidgetConfigSerializer.parse(parseJson('{"privacy_url":"sample"}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget",
  ]);
});

test("ai_agents.widget.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}',
  });
  await client.aiAgents.widget.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AiAgentWidgetConfigSerializer.parse(parseJson('{"privacy_url":"sample"}'))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget",
  ]);
});

test("ai_agents.widget.disable", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}',
  });
  await client.aiAgents.widget.disable(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget/disable",
  ]);
});

test("ai_agents.widget.rotate", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}',
  });
  await client.aiAgents.widget.rotate(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget/rotate",
  ]);
});
