// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateCodeSessionRequestSerializer,
  UpdateCodeSessionRequestSerializer,
  ForkCodeSessionRequestSerializer,
  CodePullRequestRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("code.sessions.code_list_organization_sessions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view"}]',
  });
  await client.code.sessions.codeListOrganizationSessions(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions",
  ]);
});

test("code.sessions.code_list_sessions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"access":{"can_delete":false,"can_fork":false,"can_manage":true,"can_prompt":true,"can_read_transcript":false},"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","is_owner":true,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"user","name":"sample"},"permission_mode":"auto","phase":"suspended","purpose":"automated","repositories":[{"cloned":true,"name":"sample","provider":"gitlab","url":"sample"}],"suspended":false,"title":"sample","title_source":"agent","visibility":"team_view"}]',
  });
  await client.code.sessions.codeListSessions(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions",
  ]);
});

test("code.sessions.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access":{"can_delete":false,"can_fork":false,"can_manage":false,"can_prompt":false,"can_read_transcript":false},"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_owner":false,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"service_account","name":"sample"},"permission_mode":"ask","phase":"terminating","purpose":"automated","repositories":[{"cloned":false,"name":"sample","provider":"github","url":"sample"}],"suspended":true,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}',
  });
  await client.code.sessions.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateCodeSessionRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions",
  ]);
});

test("code.sessions.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access":{"can_delete":false,"can_fork":false,"can_manage":false,"can_prompt":false,"can_read_transcript":false},"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_owner":false,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"service_account","name":"sample"},"permission_mode":"ask","phase":"terminating","purpose":"automated","repositories":[{"cloned":false,"name":"sample","provider":"github","url":"sample"}],"suspended":true,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}',
  });
  await client.code.sessions.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("code.sessions.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.code.sessions.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("code.sessions.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access":{"can_delete":false,"can_fork":false,"can_manage":false,"can_prompt":false,"can_read_transcript":false},"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_owner":false,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"service_account","name":"sample"},"permission_mode":"ask","phase":"terminating","purpose":"automated","repositories":[{"cloned":false,"name":"sample","provider":"github","url":"sample"}],"suspended":true,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}',
  });
  await client.code.sessions.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateCodeSessionRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("code.sessions.abort", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: "{}",
  });
  await client.code.sessions.abort(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/abort",
  ]);
});

test("code.sessions.list_agents", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"description":"sample","mode":"sample","name":"sample"}]',
  });
  await client.code.sessions.listAgents(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/agents",
  ]);
});

test("code.sessions.list_changes", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"diff":"sample","files":[{"additions":-9007199254740993,"deletions":-9007199254740993,"path":"sample","status":"sample"}]}',
  });
  await client.code.sessions.listChanges(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/changes",
  ]);
});

test("code.sessions.list_commands", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"kind":"command","name":"sample","source":"sample"}]',
  });
  await client.code.sessions.listCommands(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/commands",
  ]);
});

test("code.sessions.compact", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.code.sessions.compact(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/compact",
  ]);
});

test("code.sessions.retrieve_context", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"cache_read":-9007199254740993,"cache_write":9007199254740993,"input":9007199254740993,"output":-9007199254740993,"reasoning":9007199254740993,"used_tokens":-9007199254740993}',
  });
  await client.code.sessions.retrieveContext(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/context",
  ]);
});

test("code.sessions.fork", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access":{"can_delete":false,"can_fork":false,"can_manage":false,"can_prompt":false,"can_read_transcript":false},"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_owner":false,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"service_account","name":"sample"},"permission_mode":"ask","phase":"terminating","purpose":"automated","repositories":[{"cloned":false,"name":"sample","provider":"github","url":"sample"}],"suspended":true,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}',
  });
  await client.code.sessions.fork(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ForkCodeSessionRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/fork",
  ]);
});

test("code.sessions.retrieve_network", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"always_allowed":["platform_api"],"blocked":[{"count":-9007199254740993,"destination":"sample","last_seen":"2023-12-31T23:59:59.999-05:30"}],"blocked_available":false,"lists":["sample"],"window_secs":9007199254740993}',
  });
  await client.code.sessions.retrieveNetwork(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/network",
  ]);
});

test("code.sessions.list_ports", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ports":[{"declared":false,"detected":false,"port":2147483647}],"skipped":[{"port":-123456789,"reason":"sample"}]}',
  });
  await client.code.sessions.listPorts(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/ports",
  ]);
});

test("code.sessions.update_preview_authorize", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: "{}",
  });
  await client.code.sessions.updatePreviewAuthorize(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    1
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview-authorize/1",
  ]);
});

test("code.sessions.pull_request", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"branch":"sample","repository":"sample","url":"sample"}',
  });
  await client.code.sessions.pullRequest(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CodePullRequestRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/pull-request",
  ]);
});

test("code.sessions.list_resources", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"measured_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.code.sessions.listResources(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/resources",
  ]);
});

test("code.sessions.retry", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access":{"can_delete":false,"can_fork":false,"can_manage":false,"can_prompt":false,"can_read_transcript":false},"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_owner":false,"last_activity_at":"2023-12-31T23:59:59.999-05:30","name":"sample","owner":{"kind":"service_account","name":"sample"},"permission_mode":"ask","phase":"terminating","purpose":"automated","repositories":[{"cloned":false,"name":"sample","provider":"github","url":"sample"}],"suspended":true,"title":"sample","title_source":"agent","visibility":"team_view","failed_prompts":9007199254740993,"queued_prompts":-9007199254740993,"retry_pending":true}',
  });
  await client.code.sessions.retry(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry",
  ]);
});

test("code.sessions.retrieve_shell_output", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"cursor":-9007199254740993,"output":"sample","skipped":false}',
  });
  await client.code.sessions.retrieveShellOutput(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "command_id"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/shell/command_id/output",
  ]);
});
