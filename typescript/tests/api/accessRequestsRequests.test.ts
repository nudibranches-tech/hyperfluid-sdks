// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateAccessRequestBodySerializer,
  DecideAccessRequestBodySerializer,
  RejectAccessRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("access_requests.requests.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}',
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

test("access_requests.requests.list_mine", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"created_at":"2023-12-31T23:59:59.999-05:30","kind":"endorse"}],"can_cancel":false,"can_decide":true,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":false,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"feature","state":"approved","updated_at":"2024-03-15T10:30:45.123+02:00"}],"total":9007199254740993}',
  });
  await client.accessRequests.requests.listMine("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/mine",
  ]);
});

test("access_requests.requests.list_to_review", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"items":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"created_at":"2023-12-31T23:59:59.999-05:30","kind":"endorse"}],"can_cancel":false,"can_decide":true,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":false,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"feature","state":"approved","updated_at":"2024-03-15T10:30:45.123+02:00"}],"total":9007199254740993}',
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
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}',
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
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}',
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
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.accessRequests.requests.cancel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel",
  ]);
});

test("access_requests.requests.reject", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}',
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

test("access_requests.requests.retry", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.accessRequests.requests.retry(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry",
  ]);
});
