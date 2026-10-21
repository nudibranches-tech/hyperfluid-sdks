// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, UpdatePermissionPolicyRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_agent_chat.permission_policy.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allow_all":false,"preset":"default","tools":[{"action":"deny","tool":"sample"}]}',
  });
  await client.devWorkstationsAgentChat.permissionPolicy.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy",
  ]);
});

test("dev_workstations_agent_chat.permission_policy.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allow_all":false,"preset":"default","tools":[{"action":"deny","tool":"sample"}]}',
  });
  await client.devWorkstationsAgentChat.permissionPolicy.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdatePermissionPolicyRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy",
  ]);
});

test("dev_workstations_agent_chat.permission_policy.reset_session", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsAgentChat.permissionPolicy.resetSession(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy/reset-session",
  ]);
});
