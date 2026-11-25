// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  RedTeamOwnerValidationRequestSerializer,
  RedTeamTriageRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("red_team.findings.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"absent_from_last_complete_run":false,"fingerprint":"sample","first_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","last_seen_run_id":"00000000-0000-0000-0000-000000000000","last_verdict":"rejected","repository_id":"00000000-0000-0000-0000-000000000000","title":"sample"}]',
  });
  await client.redTeam.findings.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings",
  ]);
});

test("red_team.findings.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"identity":{"absent_from_last_complete_run":false,"fingerprint":"sample","first_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","last_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_verdict":"rejected","repository_id":"00000000-0000-0000-0000-000000000000","title":"sample"},"occurrences":[{"fingerprint":"sample","id":"00000000-0000-0000-0000-000000000000","record":{"verdict":"confirmed","conditions":[{"description":"sample","kind":"user_interaction"}],"confidence":{"reason":"sample","score":"medium"},"description":"sample","evidence":[{"description":"sample","file":"sample","line":-9007199254740993}],"execution":{"attacker_perspective":"sample","instructions":["sample"],"observed_result":"sample","payloads":["sample"]},"fingerprint":"sample","intended_behavior":"sample","remediation":{"strategy":"sample"},"root_cause":"sample","severity":{"impact":{"reason":"sample","score":"informational"},"likelihood":{"reason":"sample","score":"critical"},"overall_severity":"medium"},"title":"sample","trace":[{"description":"sample","file":"sample","kind":"sink","line":-9007199254740993,"scope":"sample"}]},"run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","title":"sample","verdict":"needs_validation"}]}',
  });
  await client.redTeam.findings.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("red_team.findings.list_events", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"actor_kind":"system","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","identity_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"verdict_change","to_state":"fixed"}]',
  });
  await client.redTeam.findings.listEvents(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/events",
  ]);
});

test("red_team.findings.update_owner_validation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"absent_from_last_complete_run":false,"fingerprint":"sample","first_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","last_seen_run_id":"00000000-0000-0000-0000-000000000000","last_verdict":"rejected","repository_id":"00000000-0000-0000-0000-000000000000","title":"sample"}',
  });
  await client.redTeam.findings.updateOwnerValidation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    RedTeamOwnerValidationRequestSerializer.parse(parseJson('{"validated":true}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/owner-validation",
  ]);
});

test("red_team.findings.retest", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_revoked":false,"lineage":"ad_hoc","organization_id":"00000000-0000-0000-0000-000000000000","prior_context":"full","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requested_by_kind":"user","scope_paths":["sample"],"status":"incomplete","trigger":"manual"}',
  });
  await client.redTeam.findings.retest(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/retest",
  ]);
});

test("red_team.findings.update_triage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"absent_from_last_complete_run":false,"fingerprint":"sample","first_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","last_seen_run_id":"00000000-0000-0000-0000-000000000000","last_verdict":"rejected","repository_id":"00000000-0000-0000-0000-000000000000","title":"sample"}',
  });
  await client.redTeam.findings.updateTriage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    RedTeamTriageRequestSerializer.parse(parseJson('{"state":"false_positive"}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/triage",
  ]);
});
