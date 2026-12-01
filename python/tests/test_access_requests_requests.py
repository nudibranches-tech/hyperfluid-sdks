# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateAccessRequestBody,
    DecideAccessRequestBody,
    RejectAccessRequestBody,
)

from perseid_mock import call, decode, mock


class AccessRequestsRequestsTest(unittest.TestCase):
    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.access_requests.requests.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateAccessRequestBody,
                '{"justification":"sample","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests"
            ],
        )

    def test_list_mine(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"created_at":"2023-12-31T23:59:59.999-05:30","kind":"endorse"}],"can_cancel":false,"can_decide":true,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":false,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"feature","state":"approved","updated_at":"2024-03-15T10:30:45.123+02:00"}],"total":9007199254740993}',
        )
        call(
            client.access_requests.requests.list_mine,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/mine"
            ],
        )

    def test_list_to_review(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"created_at":"2023-12-31T23:59:59.999-05:30","kind":"endorse"}],"can_cancel":false,"can_decide":true,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":false,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"feature","state":"approved","updated_at":"2024-03-15T10:30:45.123+02:00"}],"total":9007199254740993}',
        )
        call(
            client.access_requests.requests.list_to_review,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/to-review"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.access_requests.requests.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_approve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.access_requests.requests.approve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(DecideAccessRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/approve"
            ],
        )

    def test_cancel(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.access_requests.requests.cancel,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel"
            ],
        )

    def test_reject(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.access_requests.requests.reject,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(RejectAccessRequestBody, '{"reason":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/reject"
            ],
        )

    def test_retry(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"created_at":"2024-03-15T10:30:45.123+02:00","kind":"approve"}],"can_cancel":true,"can_decide":false,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":true,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"permission_sensitive","state":"closed","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.access_requests.requests.retry,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry"
            ],
        )
