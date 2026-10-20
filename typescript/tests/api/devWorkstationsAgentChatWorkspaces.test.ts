// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, SessionWorkspaceRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_agent_chat.workspaces.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"branches":["sample"],"current_branch":"sample","worktrees":[{"branch":"sample","is_main":false,"path":"sample"}]}',
  });
  await client.devWorkstationsAgentChat.workspaces.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces",
  ]);
});

test("dev_workstations_agent_chat.workspaces.prepare", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"branch":"sample","directory":"sample","repo":"sample","worktree":true}',
  });
  await client.devWorkstationsAgentChat.workspaces.prepare(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SessionWorkspaceRequestSerializer.parse(
      parseJson('{"mode":"branch","repo":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces/prepare",
  ]);
});
