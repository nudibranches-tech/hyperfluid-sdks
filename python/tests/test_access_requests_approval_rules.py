# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class AccessRequestsApprovalRulesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"rules":[{"is_default":false,"key":"llm_key_limit","required_approvals":2147483647}]}',
        )
        call(
            client.access_requests.approval_rules.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules"
            ],
        )

    def test_preset(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"requests":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"created_at":"2023-12-31T23:59:59.999-05:30","kind":"endorse"}],"can_cancel":false,"can_decide":true,"created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2023-12-31T23:59:59.999-05:30","folded":false,"id":"00000000-0000-0000-0000-000000000000","justification":"sample","kind":"llm_key_limit","needs_platform":false,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":123456789,"rule_key":"feature","state":"approved","updated_at":"2024-03-15T10:30:45.123+02:00"}],"unchanged":["permission"]}',
        )
        call(
            client.access_requests.approval_rules.preset,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/approval-rules/preset"
            ],
        )
