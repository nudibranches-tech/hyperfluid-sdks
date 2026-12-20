# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateAccessRequestBody,
    ExplainAccessBody,
    DecideAccessRequestBody,
    NarrowAccessRequestBody,
    RejectAccessRequestBody,
    RenewAccessRequestBody,
)

from perseid_mock import call, decode, mock


class AccessRequestsRequestsTest(unittest.TestCase):
    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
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

    def test_explain(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"action":"sample","allowed":true,"min_role":"editor","my_roles_here":["sample"],"reason":"guardrail_blocked","requestable":true,"resource_id":"sample"}]',
        )
        call(
            client.access_requests.requests.explain,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                ExplainAccessBody,
                '{"checks":[{"action":"managed_postgresql_backup:delete"}]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/explain"
            ],
        )

    def test_list_mine(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"context_recorded":true,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":2147483647,"can_cancel":true,"can_decide":false,"can_narrow":false,"can_relinquish":false,"can_remind":false,"can_renew":false,"channel":"link","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"00000000-0000-0000-0000-000000000000","invalidated_approvals":[{"approved_at":"2023-12-31T23:59:59.999-05:30","display":"sample","id":"00000000-0000-0000-0000-000000000000","invalidated_at":"2023-12-31T23:59:59.999-05:30","reason":"narrowed"}],"justification":"sample","kind":"llm_key_limit","needs_platform":true,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":false,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"required_approvals":-123456789,"rule_key":"permission_sensitive","self_endorsed":true,"state":"pending","untrusted_text":{"comments":[{"approval_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","text":"sample"}],"justification":"sample"},"updated_at":"2023-12-31T23:59:59.999-05:30"}],"total":9007199254740993}',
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

    def test_preview(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"keys":["sample"],"outcome":"already_open","required_approvals":2147483647,"rule_key":"permission_sensitive","sensitive_reasons":["billable"]}',
        )
        call(
            client.access_requests.requests.preview,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateAccessRequestBody,
                '{"justification":"sample","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/preview"
            ],
        )

    def test_list_register(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"approvals":-2147483648,"approvers":[{"account_deleted":false,"display":"sample","email":"alice@example.com"}],"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","route":"direct"}]}',
        )
        call(
            client.access_requests.requests.list_register,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/register"
            ],
        )

    def test_retrieve_summary(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"ending_soon":[{"ends_at":"2023-12-31T23:59:59.999-05:30","label_key":"sample","request_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","scope_path":"sample"}],"mine_open":123456789,"to_review":123456789,"to_review_closing_soon":-2147483648,"to_review_hidden_need_owner":2147483647,"to_review_sensitive":-123456789}',
        )
        call(
            client.access_requests.requests.retrieve_summary,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/summary"
            ],
        )

    def test_list_to_review(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"context_recorded":true,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":2147483647,"can_cancel":true,"can_decide":false,"can_narrow":false,"can_relinquish":false,"can_remind":false,"can_renew":false,"channel":"link","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":false,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"00000000-0000-0000-0000-000000000000","invalidated_approvals":[{"approved_at":"2023-12-31T23:59:59.999-05:30","display":"sample","id":"00000000-0000-0000-0000-000000000000","invalidated_at":"2023-12-31T23:59:59.999-05:30","reason":"narrowed"}],"justification":"sample","kind":"llm_key_limit","needs_platform":true,"organization_id":"00000000-0000-0000-0000-000000000000","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":false,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"required_approvals":-123456789,"rule_key":"permission_sensitive","self_endorsed":true,"state":"pending","untrusted_text":{"comments":[{"approval_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","text":"sample"}],"justification":"sample"},"updated_at":"2023-12-31T23:59:59.999-05:30"}],"total":9007199254740993}',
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
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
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
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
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
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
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

    def test_retrieve_impact(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"impact_hash":"sample","keys":[{"description":"sample","held_by_target":false,"key":"sample","outlives_access":true,"risk_tags":["mints_durable"]}],"requester_holds_role":false,"role_grew_since_asked":true,"roles_are_live":false,"rule":{"required_now":-123456789,"rule_key":"quota","sensitive_reasons":["mints_durable"]},"scope":{"everywhere":true},"tag_counts":{"alpha":-2147483648},"writes":[{"effect":"makes_permanent","principal":{"display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","principal_type":"sample"}}]}',
        )
        call(
            client.access_requests.requests.retrieve_impact,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/impact"
            ],
        )

    def test_narrow(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.access_requests.requests.narrow,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                NarrowAccessRequestBody,
                '{"comment":"sample","payload":{"target":{"type":"permission","key":"sample"}}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/narrow"
            ],
        )

    def test_reject(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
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

    def test_relinquish(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.access_requests.requests.relinquish,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/relinquish"
            ],
        )

    def test_remind(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.access_requests.requests.remind,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/remind"
            ],
        )

    def test_renew(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.access_requests.requests.renew,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                RenewAccessRequestBody,
                '{"duration_hours":-2147483648,"justification":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/renew"
            ],
        )

    def test_replace(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.access_requests.requests.replace,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateAccessRequestBody,
                '{"justification":"sample","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/replace"
            ],
        )

    def test_retry(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approvals":[{"approver":{"display":"sample","email":"alice@example.com","user_id":"00000000-0000-0000-0000-000000000000"},"context_recorded":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kind":"endorse"}],"approvals_count":123456789,"can_cancel":false,"can_decide":true,"can_narrow":false,"can_relinquish":true,"can_remind":false,"can_renew":true,"channel":"console","created_at":"2023-12-31T23:59:59.999-05:30","decided_by_platform":true,"expires_at":"2024-03-15T10:30:45.123+02:00","folded":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","display":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","invalidated_at":"2024-03-15T10:30:45.123+02:00","reason":"narrowed"}],"justification":"sample","kind":"permission","needs_platform":true,"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","payload":{"kind":"permission","payload":{"target":{"type":"permission","key":"sample"}}},"platform_second_approver":true,"read_only":false,"requester":{"display":"sample","email":"alice@example.com","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"required_approvals":-2147483648,"rule_key":"service_account","self_endorsed":false,"state":"approved","untrusted_text":{"comments":[{"approval_id":"00000000-0000-0000-0000-000000000000","text":"sample"}],"justification":"sample"},"updated_at":"2024-03-15T10:30:45.123+02:00"}',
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
