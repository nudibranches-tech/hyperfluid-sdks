// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  RuleDraftSerializer,
  EvaluateRulesRequestSerializer,
  UpdateRuleRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.approval_rules.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"basis_version":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","reason":"sample","seeded":true,"updated_at":"2023-12-31T23:59:59.999-05:30","version":-123456789,"when":{"type":"external"}}]',
  });
  await client.yggdrasil.approvalRules.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules",
  ]);
});

test("yggdrasil.approval_rules.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"basis_version":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","reason":"sample","seeded":true,"updated_at":"2023-12-31T23:59:59.999-05:30","version":-123456789,"when":{"type":"external"}}',
  });
  await client.yggdrasil.approvalRules.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    RuleDraftSerializer.parse(
      parseJson(
        '{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"reason":"sample","when":{"type":"external"}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules",
  ]);
});

test("yggdrasil.approval_rules.evaluate", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"facts":{"models":[{"external":true,"resource":"sample"}],"monthly_credits":9007199254740993,"resources":[{"id":"sample","kind":"bucket"}]},"needed":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}],"partial":true,"rules":[{"rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":-123456789}]}',
  });
  await client.yggdrasil.approvalRules.evaluate(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    EvaluateRulesRequestSerializer.parse(
      parseJson(
        '{"from":"draft","spec":{"capabilities":[{"slug":"sample","title":"sample"}]}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/evaluate",
  ]);
});

test("yggdrasil.approval_rules.list_history", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"action":"deleted","at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_id":"00000000-0000-0000-0000-000000000000","version":123456789}]',
  });
  await client.yggdrasil.approvalRules.listHistory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/history",
  ]);
});

test("yggdrasil.approval_rules.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"basis_version":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","reason":"sample","seeded":true,"updated_at":"2023-12-31T23:59:59.999-05:30","version":-123456789,"when":{"type":"external"}}',
  });
  await client.yggdrasil.approvalRules.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateRuleRequestSerializer.parse(
      parseJson(
        '{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"reason":"sample","when":{"type":"external"},"version":123456789}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("yggdrasil.approval_rules.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.yggdrasil.approvalRules.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
