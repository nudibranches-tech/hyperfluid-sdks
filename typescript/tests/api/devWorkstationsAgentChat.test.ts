// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdatePermissionPolicyRequestSerializer,
  QuestionReplyRequestSerializer,
  CreateSessionRequestSerializer,
  PostMessageRequestSerializer,
  PermissionReplyRequestSerializer,
  SessionWorkspaceRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_agent_chat.list_dev_workstation_agent_catalog", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"default_system_prompt":"sample","description":"sample","id":"sample","layout":"sample","name":"sample"}]',
  });
  await client.devWorkstationsAgentChat.listDevWorkstationAgentCatalog(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/catalog",
  ]);
});

test("dev_workstations_agent_chat.list_dev_workstation_agent_files", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"name":"sample","path":"sample"}]',
  });
  await client.devWorkstationsAgentChat.listDevWorkstationAgentFiles(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/files",
  ]);
});

test("dev_workstations_agent_chat.list_dev_workstation_agent_models", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"id":"sample","label":"sample","provider":"sample"}]',
  });
  await client.devWorkstationsAgentChat.listDevWorkstationAgentModels(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/models",
  ]);
});

test("dev_workstations_agent_chat.list_dev_workstation_agent_modes", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"description":"sample","mode":"sample","name":"sample"}]',
  });
  await client.devWorkstationsAgentChat.listDevWorkstationAgentModes(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/modes",
  ]);
});

test("dev_workstations_agent_chat.retrieve_dev_workstation_agent_permission_policy", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allow_all":false,"preset":"default","tools":[{"action":"deny","tool":"sample"}]}',
  });
  await client.devWorkstationsAgentChat.retrieveDevWorkstationAgentPermissionPolicy(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy",
  ]);
});

test("dev_workstations_agent_chat.update_dev_workstation_agent_permission_policy", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allow_all":false,"preset":"default","tools":[{"action":"deny","tool":"sample"}]}',
  });
  await client.devWorkstationsAgentChat.updateDevWorkstationAgentPermissionPolicy(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdatePermissionPolicyRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy",
  ]);
});

test("dev_workstations_agent_chat.agent_permission_policy_reset_session_dev_workstation", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.agentPermissionPolicyResetSessionDevWorkstation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy/reset-session",
  ]);
});

test("dev_workstations_agent_chat.list_dev_workstation_agent_permissions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"action":"sample","id":"sample","resources":["sample"],"session_id":"sample"}]',
  });
  await client.devWorkstationsAgentChat.listDevWorkstationAgentPermissions(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permissions",
  ]);
});

test("dev_workstations_agent_chat.list_dev_workstation_agent_questions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"id":"sample","questions":[{"custom":false,"header":"sample","multiple":true,"options":[{"description":"sample","label":"sample"}],"question":"sample"}],"session_id":"sample"}]',
  });
  await client.devWorkstationsAgentChat.listDevWorkstationAgentQuestions(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions",
  ]);
});

test("dev_workstations_agent_chat.reject_dev_workstation_agent_question", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.rejectDevWorkstationAgentQuestion(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "rid"
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reject",
  ]);
});

test("dev_workstations_agent_chat.reply_dev_workstation_agent_question", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.replyDevWorkstationAgentQuestion(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "rid",
    QuestionReplyRequestSerializer.parse(parseJson('{"answers":[["sample"]]}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reply",
  ]);
});

test("dev_workstations_agent_chat.list_dev_workstation_agent_sessions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"sample","id":"sample","title":"sample"}]',
  });
  await client.devWorkstationsAgentChat.listDevWorkstationAgentSessions(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions",
  ]);
});

test("dev_workstations_agent_chat.create_dev_workstation_agent_session", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"catalog_id":"sample","id":"sample"}',
  });
  await client.devWorkstationsAgentChat.createDevWorkstationAgentSession(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateSessionRequestSerializer.parse(parseJson('{"catalog_id":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions",
  ]);
});

test("dev_workstations_agent_chat.delete_dev_workstation_agent_session", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.deleteDevWorkstationAgentSession(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid"
  );
  assert.deepEqual(requests, [
    "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid",
  ]);
});

test("dev_workstations_agent_chat.abort_dev_workstation_agent_session", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.abortDevWorkstationAgentSession(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid"
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/abort",
  ]);
});

test("dev_workstations_agent_chat.compact_dev_workstation_agent_session", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.compactDevWorkstationAgentSession(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid"
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/compact",
  ]);
});

test("dev_workstations_agent_chat.list_dev_workstation_agent_session_messages", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"completed":false,"content":"sample","created_at":"sample","id":"sample","parts":[{"kind":"text","text":"sample"}],"role":"user","session_id":"sample"}]',
  });
  await client.devWorkstationsAgentChat.listDevWorkstationAgentSessionMessages(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages",
  ]);
});

test("dev_workstations_agent_chat.create_dev_workstation_agent_session_message", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.createDevWorkstationAgentSessionMessage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid",
    PostMessageRequestSerializer.parse(parseJson('{"content":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages",
  ]);
});

test("dev_workstations_agent_chat.retrieve_dev_workstation_agent_session_message_part_content", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/octet-stream",
    body: "sample",
  });
  await client.devWorkstationsAgentChat.retrieveDevWorkstationAgentSessionMessagePartContent(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid",
    "mid",
    "pid"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages/mid/parts/pid/content",
  ]);
});

test("dev_workstations_agent_chat.reply_dev_workstation_agent_session_permission", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.replyDevWorkstationAgentSessionPermission(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "sid",
    "rid",
    PermissionReplyRequestSerializer.parse(parseJson('{"reply":"once"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/permissions/rid/reply",
  ]);
});

test("dev_workstations_agent_chat.list_dev_workstation_agent_workspaces", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"branches":["sample"],"current_branch":"sample","worktrees":[{"branch":"sample","is_main":false,"path":"sample"}]}',
  });
  await client.devWorkstationsAgentChat.listDevWorkstationAgentWorkspaces(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces",
  ]);
});

test("dev_workstations_agent_chat.agent_workspaces_prepare_dev_workstation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"branch":"sample","directory":"sample","repo":"sample","worktree":true}',
  });
  await client.devWorkstationsAgentChat.agentWorkspacesPrepareDevWorkstation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SessionWorkspaceRequestSerializer.parse(
      parseJson('{"mode":"branch","repo":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces/prepare",
  ]);
});
