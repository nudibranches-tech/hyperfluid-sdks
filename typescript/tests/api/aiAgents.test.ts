// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateAiAgentRequestSerializer,
  UpdateAiAgentRequestSerializer,
  AskAiAgentRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("ai_agents.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"budgets":{},"created_at":"2023-12-31T23:59:59.999-05:30","data_sources":[{"data_dock_id":"00000000-0000-0000-0000-000000000000","slug":"sample"}],"desired_state":"Running","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"},"interfaces":["sample"],"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","owner_user_id":"sample","question_set":["sample"],"slug":"sample","status":{"phase":"sample"},"system_prompt":"sample","tools":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}]',
  });
  await client.aiAgents.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents",
  ]);
});

test("ai_agents.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"budgets":{},"created_at":"2023-12-31T23:59:59.999-05:30","data_sources":[{"data_dock_id":"00000000-0000-0000-0000-000000000000","slug":"sample"}],"desired_state":"Running","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"},"interfaces":["sample"],"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","owner_user_id":"sample","question_set":["sample"],"slug":"sample","status":{"phase":"sample"},"system_prompt":"sample","tools":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.aiAgents.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateAiAgentRequestSerializer.parse(
      parseJson(
        '{"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents",
  ]);
});

test("ai_agents.list_capabilities", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"capabilities":[{"capability":"sample","default_enabled":false,"description":"sample","name":"sample","needs_data_source":false,"preamble":"sample","tools":["sample"]}]}',
  });
  await client.aiAgents.listCapabilities("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/capabilities",
  ]);
});

test("ai_agents.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"budgets":{},"created_at":"2023-12-31T23:59:59.999-05:30","data_sources":[{"data_dock_id":"00000000-0000-0000-0000-000000000000","slug":"sample"}],"desired_state":"Running","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"},"interfaces":["sample"],"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","owner_user_id":"sample","question_set":["sample"],"slug":"sample","status":{"phase":"sample"},"system_prompt":"sample","tools":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.aiAgents.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ai_agents.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.aiAgents.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ai_agents.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"budgets":{},"created_at":"2023-12-31T23:59:59.999-05:30","data_sources":[{"data_dock_id":"00000000-0000-0000-0000-000000000000","slug":"sample"}],"desired_state":"Running","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"},"interfaces":["sample"],"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","owner_user_id":"sample","question_set":["sample"],"slug":"sample","status":{"phase":"sample"},"system_prompt":"sample","tools":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.aiAgents.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateAiAgentRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ai_agents.ask", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"answer":"sample","session_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
  });
  await client.aiAgents.ask(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AskAiAgentRequestSerializer.parse(parseJson('{"question":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/ask",
  ]);
});

test("ai_agents.list_mail_stats", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"enabled":false,"errors":9007199254740993,"ignored_senders":-9007199254740993,"received":-9007199254740993,"replied":9007199254740993}',
  });
  await client.aiAgents.listMailStats(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/mail-stats",
  ]);
});

test("ai_agents.retrieve_memory", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: "{}",
  });
  await client.aiAgents.retrieveMemory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/memory",
  ]);
});

test("ai_agents.list_sessions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"sessions":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","interface":"sample","last_activity_at":"2024-03-15T10:30:45.123+02:00","turns":9007199254740993}]}',
  });
  await client.aiAgents.listSessions(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions",
  ]);
});

test("ai_agents.retrieve_session", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"turns":[{"content":"sample","created_at":"2023-12-31T23:59:59.999-05:30","role":"sample"}]}',
  });
  await client.aiAgents.retrieveSession(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ai_agents.delete_session", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.aiAgents.deleteSession(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
