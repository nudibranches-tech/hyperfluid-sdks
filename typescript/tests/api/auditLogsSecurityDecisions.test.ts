// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("audit_logs.security_decisions.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"logs":[{"decision":"sample","evaluated_switches":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"operation":"sample","resource_path":"sample","resource_type":"sample","user_context":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"user_id":"sample"}]}',
  });
  await client.auditLogs.securityDecisions.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-logs/security-decisions",
  ]);
});
