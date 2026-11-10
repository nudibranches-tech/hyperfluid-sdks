// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, LiftAgentVerdictBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("agent_verdicts.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"active":false,"created_at":"2024-03-15T10:30:45.123+02:00","evidence":{"rule":"looping_agent","count":123456789,"fingerprint":"sample","threshold":-123456789,"window_end":"2024-03-15T10:30:45.123+02:00","window_start":"2023-12-31T23:59:59.999-05:30"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","rule":"looping_agent","service_account_id":"00000000-0000-0000-0000-000000000000"}]',
  });
  await client.agentVerdicts.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent-verdicts",
  ]);
});

test("agent_verdicts.lift", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"active":false,"created_at":"2024-03-15T10:30:45.123+02:00","evidence":{"rule":"looping_agent","count":123456789,"fingerprint":"sample","threshold":-123456789,"window_end":"2024-03-15T10:30:45.123+02:00","window_start":"2023-12-31T23:59:59.999-05:30"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","rule":"looping_agent","service_account_id":"00000000-0000-0000-0000-000000000000"}',
  });
  await client.agentVerdicts.lift(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    LiftAgentVerdictBodySerializer.parse(parseJson('{"reason":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent-verdicts/3fa85f64-5717-4562-b3fc-2c963f66afa6/lift",
  ]);
});
