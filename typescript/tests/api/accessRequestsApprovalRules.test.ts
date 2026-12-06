// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("access_requests.approval_rules.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"rules":[{"is_default":false,"key":"service_account","legacy_default":true,"required_approvals":-2147483648}]}',
  });
  await client.accessRequests.approvalRules.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules",
  ]);
});

test("access_requests.approval_rules.list_history", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"applied_at":"2023-12-31T23:59:59.999-05:30","approvals":123456789,"rule_key":"permission","to":-123456789}]',
  });
  await client.accessRequests.approvalRules.listHistory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules/history",
  ]);
});

test("access_requests.approval_rules.preset", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"requests":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"context_recorded":true,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":2147483647,"can_cancel":true,"can_decide":false,"can_narrow":false,"can_relinquish":false,"can_remind":false,"can_renew":false,"channel":"link","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"00000000-0000-0000-0000-000000000000","invalidated_approvals":[{"approved_at":"2023-12-31T23:59:59.999-05:30","display":"sample","id":"00000000-0000-0000-0000-000000000000","invalidated_at":"2023-12-31T23:59:59.999-05:30","reason":"narrowed"}],"justification":"sample","kind":"llm_key_limit","needs_platform":true,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":false,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"required_approvals":-123456789,"rule_key":"permission_sensitive","self_endorsed":true,"state":"pending","untrusted_text":{"comments":[{"approval_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","text":"sample"}],"justification":"sample"},"updated_at":"2023-12-31T23:59:59.999-05:30"}],"unchanged":["permission"]}',
  });
  await client.accessRequests.approvalRules.preset(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules/preset",
  ]);
});
