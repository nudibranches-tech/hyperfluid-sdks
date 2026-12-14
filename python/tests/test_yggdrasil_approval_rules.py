# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import RuleDraft, EvaluateRulesRequest, UpdateRuleRequest

from perseid_mock import call, decode, mock


class YggdrasilApprovalRulesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"basis_version":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","reason":"sample","seeded":true,"updated_at":"2023-12-31T23:59:59.999-05:30","version":-123456789,"when":{"type":"external"}}]',
        )
        call(
            client.yggdrasil.approval_rules.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"basis_version":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","reason":"sample","seeded":true,"updated_at":"2023-12-31T23:59:59.999-05:30","version":-123456789,"when":{"type":"external"}}',
        )
        call(
            client.yggdrasil.approval_rules.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                RuleDraft,
                '{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"reason":"sample","when":{"type":"external"}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules"
            ],
        )

    def test_evaluate(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"facts":{"models":[{"external":true,"resource":"sample"}],"monthly_credits":9007199254740993,"resources":[{"id":"sample","kind":"bucket"}]},"needed":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}],"partial":true,"rules":[{"rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":-123456789}]}',
        )
        call(
            client.yggdrasil.approval_rules.evaluate,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                EvaluateRulesRequest,
                '{"from":"draft","spec":{"capabilities":[{"slug":"sample","title":"sample"}]}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/evaluate"
            ],
        )

    def test_list_history(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"action":"deleted","at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_id":"00000000-0000-0000-0000-000000000000","version":123456789}]',
        )
        call(
            client.yggdrasil.approval_rules.list_history,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/history"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"basis_version":123456789,"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","reason":"sample","seeded":true,"updated_at":"2023-12-31T23:59:59.999-05:30","version":-123456789,"when":{"type":"external"}}',
        )
        call(
            client.yggdrasil.approval_rules.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                UpdateRuleRequest,
                '{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"reason":"sample","when":{"type":"external"},"version":-2147483648}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.yggdrasil.approval_rules.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/approval-rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
