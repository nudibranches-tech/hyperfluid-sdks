// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, AiAgentSlackChannelConfigSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("ai_agents.channels.slack.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allow_platform_tools":false,"discord":{"state":{"configured":false,"settled":false}},"matrix":{"relogin_pending":false,"relogin_required":true,"state":{"configured":false,"settled":false}},"slack":{"state":{"configured":false,"settled":true}}}',
  });
  await client.aiAgents.channels.slack.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AiAgentSlackChannelConfigSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/slack",
  ]);
});

test("ai_agents.channels.slack.delete", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allow_platform_tools":false,"discord":{"state":{"configured":false,"settled":false}},"matrix":{"relogin_pending":false,"relogin_required":true,"state":{"configured":false,"settled":false}},"slack":{"state":{"configured":false,"settled":true}}}',
  });
  await client.aiAgents.channels.slack.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/slack",
  ]);
});

test("ai_agents.channels.slack.retrieve_manifest", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"app_token_scope":"sample","manifest":"sample","notes":["sample"]}',
  });
  await client.aiAgents.channels.slack.retrieveManifest(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/slack/manifest",
  ]);
});
