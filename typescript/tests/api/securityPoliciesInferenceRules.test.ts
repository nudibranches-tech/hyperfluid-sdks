// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, SetInferenceRulesBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("security_policies.inference_rules.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"known_certifications":["sample"],"platform_certifications":["sample"],"rules":[{"default_value":{"type":"bool","value":false},"own_value":{"type":"bool","value":true},"platform_scoped":true,"policy":"container_apps_git_auto_sync","requires":["crd_docs"],"source":"organization","value":{"type":"bool","value":false}}],"tag_requirements":[{"certifications":["sample"],"tag":"sample"}]}',
  });
  await client.securityPolicies.inferenceRules.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies/inference-rules",
  ]);
});

test("security_policies.inference_rules.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"available":false,"known_certifications":["sample"],"platform_certifications":["sample"],"rules":[{"default_value":{"type":"bool","value":false},"own_value":{"type":"bool","value":true},"platform_scoped":true,"policy":"container_apps_git_auto_sync","requires":["crd_docs"],"source":"organization","value":{"type":"bool","value":false}}],"tag_requirements":[{"certifications":["sample"],"tag":"sample"}]}',
  });
  await client.securityPolicies.inferenceRules.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetInferenceRulesBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security-policies/inference-rules",
  ]);
});
