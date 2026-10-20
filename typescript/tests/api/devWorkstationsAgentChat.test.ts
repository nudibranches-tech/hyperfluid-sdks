// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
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
