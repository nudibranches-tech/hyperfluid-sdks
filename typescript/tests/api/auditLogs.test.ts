// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("audit_logs.get_audit_log_handler", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"actor_kind":"unknown","columns_accessed":["sample"],"event_type":"sample","id":"sample","kind":"event","oauth_id":"sample","organization_id":"00000000-0000-0000-0000-000000000000","resources":["sample"],"timestamp":"2024-03-15T10:30:45.123+02:00"}],"has_more":true,"window_start":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.auditLogs.getAuditLogHandler("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log",
  ]);
});

test("audit_logs.retrieve_freshness", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"collection_enabled":false}',
  });
  await client.auditLogs.retrieveFreshness("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log/freshness",
  ]);
});

test("audit_logs.retrieve_live", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"actor_kind":"service_account","created_at":"2023-12-31T23:59:59.999-05:30","event":{"type":"data_dock_opa_evaluation","data":{"decision_id":"sample","labels":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"path":"sample","requested_by":"sample","timestamp":"sample"}},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","oauth_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","original_timestamp":"2024-03-15T10:30:45.123+02:00"}]}',
  });
  await client.auditLogs.retrieveLive("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log/live",
  ]);
});
