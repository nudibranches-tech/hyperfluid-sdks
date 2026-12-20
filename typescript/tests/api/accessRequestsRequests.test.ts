// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateAccessRequestBodySerializer,
  ExplainAccessBodySerializer,
  DecideAccessRequestBodySerializer,
  NarrowAccessRequestBodySerializer,
  RejectAccessRequestBodySerializer,
  RenewAccessRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("access_requests.requests.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.accessRequests.requests.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateAccessRequestBodySerializer.parse(
      parseJson(
        '{"justification":"sample","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests",
  ]);
});

test("access_requests.requests.explain", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"action":"sample","allowed":true,"min_role":"editor","my_roles_here":["sample"],"reason":"guardrail_blocked","requestable":true,"resource_id":"sample"}]',
  });
  await client.accessRequests.requests.explain(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ExplainAccessBodySerializer.parse(
      parseJson('{"checks":[{"action":"managed_postgresql_backup:delete"}]}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/explain",
  ]);
});

test("access_requests.requests.list_mine", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"context_recorded":true,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":2147483647,"can_cancel":true,"can_decide":false,"can_narrow":false,"can_relinquish":false,"can_remind":false,"can_renew":false,"channel":"link","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"00000000-0000-0000-0000-000000000000","invalidated_approvals":[{"approved_at":"2023-12-31T23:59:59.999-05:30","display":"sample","id":"00000000-0000-0000-0000-000000000000","invalidated_at":"2023-12-31T23:59:59.999-05:30","reason":"narrowed"}],"justification":"sample","kind":"llm_key_limit","needs_platform":true,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":false,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"required_approvals":-123456789,"rule_key":"permission_sensitive","self_endorsed":true,"state":"pending","untrusted_text":{"comments":[{"approval_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","text":"sample"}],"justification":"sample"},"updated_at":"2023-12-31T23:59:59.999-05:30"}],"total":9007199254740993}',
  });
  await client.accessRequests.requests.listMine("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/mine",
  ]);
});

test("access_requests.requests.preview", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"keys":["sample"],"outcome":"already_open","required_approvals":2147483647,"rule_key":"permission_sensitive","sensitive_reasons":["billable"]}',
  });
  await client.accessRequests.requests.preview(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateAccessRequestBodySerializer.parse(
      parseJson(
        '{"justification":"sample","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/preview",
  ]);
});

test("access_requests.requests.list_register", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"approvals":-2147483648,"approvers":[{"account_deleted":false,"display":"sample","email":"alice@example.com"}],"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","route":"direct"}]}',
  });
  await client.accessRequests.requests.listRegister(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/register",
  ]);
});

test("access_requests.requests.retrieve_summary", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ending_soon":[{"ends_at":"2023-12-31T23:59:59.999-05:30","label_key":"sample","request_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","scope_path":"sample"}],"mine_open":123456789,"to_review":123456789,"to_review_closing_soon":-2147483648,"to_review_hidden_need_owner":2147483647,"to_review_sensitive":-123456789}',
  });
  await client.accessRequests.requests.retrieveSummary(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/summary",
  ]);
});

test("access_requests.requests.list_to_review", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"context_recorded":true,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":2147483647,"can_cancel":true,"can_decide":false,"can_narrow":false,"can_relinquish":false,"can_remind":false,"can_renew":false,"channel":"link","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"00000000-0000-0000-0000-000000000000","invalidated_approvals":[{"approved_at":"2023-12-31T23:59:59.999-05:30","display":"sample","id":"00000000-0000-0000-0000-000000000000","invalidated_at":"2023-12-31T23:59:59.999-05:30","reason":"narrowed"}],"justification":"sample","kind":"llm_key_limit","needs_platform":true,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":false,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"required_approvals":-123456789,"rule_key":"permission_sensitive","self_endorsed":true,"state":"pending","untrusted_text":{"comments":[{"approval_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","text":"sample"}],"justification":"sample"},"updated_at":"2023-12-31T23:59:59.999-05:30"}],"total":9007199254740993}',
  });
  await client.accessRequests.requests.listToReview(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/to-review",
  ]);
});

test("access_requests.requests.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.accessRequests.requests.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("access_requests.requests.approve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.accessRequests.requests.approve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DecideAccessRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/approve",
  ]);
});

test("access_requests.requests.cancel", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.accessRequests.requests.cancel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel",
  ]);
});

test("access_requests.requests.retrieve_impact", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"impact_hash":"sample","keys":[{"description":"sample","held_by_target":false,"key":"sample","outlives_access":true,"risk_tags":["mints_durable"]}],"requester_holds_role":false,"role_grew_since_asked":true,"roles_are_live":false,"rule":{"required_now":-123456789,"rule_key":"quota","sensitive_reasons":["mints_durable"]},"scope":{"everywhere":true},"tag_counts":{"alpha":-2147483648},"writes":[{"effect":"makes_permanent","principal":{"display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","principal_type":"sample"}}]}',
  });
  await client.accessRequests.requests.retrieveImpact(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/impact",
  ]);
});

test("access_requests.requests.narrow", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.accessRequests.requests.narrow(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    NarrowAccessRequestBodySerializer.parse(
      parseJson(
        '{"comment":"sample","payload":{"target":{"type":"permission","key":"sample"}}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/narrow",
  ]);
});

test("access_requests.requests.reject", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.accessRequests.requests.reject(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    RejectAccessRequestBodySerializer.parse(parseJson('{"reason":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/reject",
  ]);
});

test("access_requests.requests.relinquish", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.accessRequests.requests.relinquish(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/relinquish",
  ]);
});

test("access_requests.requests.remind", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.accessRequests.requests.remind(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/remind",
  ]);
});

test("access_requests.requests.renew", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.accessRequests.requests.renew(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    RenewAccessRequestBodySerializer.parse(
      parseJson('{"duration_hours":-2147483648,"justification":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/renew",
  ]);
});

test("access_requests.requests.replace", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.accessRequests.requests.replace(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateAccessRequestBodySerializer.parse(
      parseJson(
        '{"justification":"sample","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/replace",
  ]);
});

test("access_requests.requests.retry", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.accessRequests.requests.retry(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry",
  ]);
});
