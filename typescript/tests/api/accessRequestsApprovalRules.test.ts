// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("access_requests.approval_rules.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"rules":[{"is_default":false,"key":"llm_key_limit","required_approvals":2147483647}]}',
  });
  await client.accessRequests.approvalRules.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules",
  ]);
});

test("access_requests.approval_rules.preset", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"requests":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"created_at":"2023-12-31T23:59:59.999-05:30","kind":"endorse"}],"can_cancel":false,"can_decide":true,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":false,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"feature","state":"approved","updated_at":"2024-03-15T10:30:45.123+02:00"}],"unchanged":["permission"]}',
  });
  await client.accessRequests.approvalRules.preset(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules/preset",
  ]);
});
