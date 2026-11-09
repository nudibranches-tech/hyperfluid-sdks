// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CveRuleInputSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("workload_security.cve_policies.rules.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"actions":["block_deploy"],"alert_level":"warning","conditions":{},"enabled":false,"grace_minutes":2147483647,"id":"sample","mode":"enforce","name":"sample","origin":"platform"}',
  });
  await client.workloadSecurity.cvePolicies.rules.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CveRuleInputSerializer.parse(
      parseJson(
        '{"actions":["block_deploy"],"conditions":{},"mode":"enforce","name":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/rules",
  ]);
});

test("workload_security.cve_policies.rules.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"actions":["block_deploy"],"alert_level":"warning","conditions":{},"enabled":false,"grace_minutes":2147483647,"id":"sample","mode":"enforce","name":"sample","origin":"platform"}',
  });
  await client.workloadSecurity.cvePolicies.rules.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CveRuleInputSerializer.parse(
      parseJson(
        '{"actions":["block_deploy"],"conditions":{},"mode":"enforce","name":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("workload_security.cve_policies.rules.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.workloadSecurity.cvePolicies.rules.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/workload-security/cve-policies/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
