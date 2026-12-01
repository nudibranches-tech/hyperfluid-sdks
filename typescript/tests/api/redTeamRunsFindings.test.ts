// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("red_team.runs.findings.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","record":{"verdict":"confirmed","conditions":[{"description":"sample","kind":"system_configuration"}],"confidence":{"reason":"sample","score":"medium"},"description":"sample","evidence":[{"description":"sample","file":"sample","line":-9007199254740993}],"execution":{"attacker_perspective":"sample","instructions":["sample"],"observed_result":"sample","payloads":["sample"]},"fingerprint":"sample","intended_behavior":"sample","remediation":{"strategy":"sample"},"root_cause":"sample","severity":{"impact":{"reason":"sample","score":"critical"},"likelihood":{"reason":"sample","score":"informational"},"overall_severity":"medium"},"title":"sample","trace":[{"description":"sample","file":"sample","kind":"entrypoint","line":9007199254740993,"scope":"sample"}]},"run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","title":"sample","verdict":"rejected"}]',
  });
  await client.redTeam.runs.findings.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/findings",
  ]);
});

test("red_team.runs.findings.retrieve_code_handoff", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"finding_id":"00000000-0000-0000-0000-000000000000","prompt":"sample","repository_provider":"sample","repository_url":"sample","run_id":"00000000-0000-0000-0000-000000000000"}',
  });
  await client.redTeam.runs.findings.retrieveCodeHandoff(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/code-handoff",
  ]);
});
