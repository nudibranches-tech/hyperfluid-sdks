// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, StartRedTeamRunRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("red_team.runs.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_revoked":false,"lineage":"ad_hoc","organization_id":"00000000-0000-0000-0000-000000000000","prior_context":"full","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requested_by_kind":"user","scope_paths":["sample"],"status":"incomplete","trigger":"manual"}]',
  });
  await client.redTeam.runs.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs",
  ]);
});

test("red_team.runs.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_revoked":false,"lineage":"ad_hoc","organization_id":"00000000-0000-0000-0000-000000000000","prior_context":"full","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requested_by_kind":"user","scope_paths":["sample"],"status":"incomplete","trigger":"manual"}',
  });
  await client.redTeam.runs.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    StartRedTeamRunRequestSerializer.parse(
      parseJson(
        '{"profile":"standard","repository_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs",
  ]);
});

test("red_team.runs.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_revoked":false,"lineage":"ad_hoc","organization_id":"00000000-0000-0000-0000-000000000000","prior_context":"full","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requested_by_kind":"user","scope_paths":["sample"],"status":"incomplete","trigger":"manual"}',
  });
  await client.redTeam.runs.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("red_team.runs.cancel", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_revoked":false,"lineage":"ad_hoc","organization_id":"00000000-0000-0000-0000-000000000000","prior_context":"full","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requested_by_kind":"user","scope_paths":["sample"],"status":"incomplete","trigger":"manual"}',
  });
  await client.redTeam.runs.cancel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel",
  ]);
});

test("red_team.runs.retrieve_document", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"body":"sample","bytes":123456789,"kind":"needs_validation","run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sha256":"sample"}',
  });
  await client.redTeam.runs.retrieveDocument(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "kind"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/documents/kind",
  ]);
});

test("red_team.runs.export_findings", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"findings":[{"fingerprint":"sample","id":"00000000-0000-0000-0000-000000000000","record":{"verdict":"confirmed","conditions":[{"description":"sample","kind":"third_party_dependency"}],"confidence":{"reason":"sample","score":"high"},"description":"sample","evidence":[{"description":"sample","file":"sample","line":9007199254740993}],"execution":{"attacker_perspective":"sample","instructions":["sample"],"observed_result":"sample","payloads":["sample"]},"fingerprint":"sample","intended_behavior":"sample","remediation":{"strategy":"sample"},"root_cause":"sample","severity":{"impact":{"reason":"sample","score":"medium"},"likelihood":{"reason":"sample","score":"critical"},"overall_severity":"informational"},"title":"sample","trace":[{"description":"sample","file":"sample","kind":"entrypoint","line":-9007199254740993,"scope":"sample"}]},"run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","title":"sample","verdict":"rejected"}],"format":"sample","method":"sample","run":{"created_at":"2023-12-31T23:59:59.999-05:30","git_ref":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","lineage":"tracked","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","repository_url":"sample","status":"pending"},"version":-2147483648}',
  });
  await client.redTeam.runs.exportFindings(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/export/findings",
  ]);
});

test("red_team.runs.export_sarif", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}',
  });
  await client.redTeam.runs.exportSarif(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/export/sarif",
  ]);
});

test("red_team.runs.list_validation_errors", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"errors":[{"pointer":"sample","rule":"invalid_enum"}],"run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","total":-2147483648}',
  });
  await client.redTeam.runs.listValidationErrors(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/validation-errors",
  ]);
});
