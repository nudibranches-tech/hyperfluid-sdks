// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("dev_workstations_audit.retrieve_dev_workstation_audit", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"agent_requests_recorded":false,"file_access_recorded":true,"preview_posture":"record","recording":true,"terminal_commands_recorded":true}',
  });
  await client.devWorkstationsAudit.retrieveDevWorkstationAudit(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit",
  ]);
});

test("dev_workstations_audit.list_dev_workstation_audit_transcript", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"actor":"00000000-0000-0000-0000-000000000000","event":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"id":"00000000-0000-0000-0000-000000000000","recorded_at":"2024-03-15T10:30:45.123+02:00"}]',
  });
  await client.devWorkstationsAudit.listDevWorkstationAuditTranscript(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit/transcript",
  ]);
});
