# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import ApproveChangeRequest, SignOffRequest

from perseid_mock import call, decode, mock


class YggdrasilReleasesTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"describe","number":123456789,"title":"sample"}],"check_plans":[{"example":"sample","state":"unwritten","steps":[{"expect_status":-2147483648,"method":"sample","path":"sample"}]}],"checks":[{"content":"sample","path":"sample"}],"contributors":["00000000-0000-0000-0000-000000000000"],"digests":{"alpha":"sample"},"examples":["sample"],"next":{"step":"write_needs","who":[{"kind":"user"}]},"pins":[{"action":"return","at":"2024-03-15T10:30:45.123+02:00","environment":"staging","id":"00000000-0000-0000-0000-000000000000","release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"release":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","patch":-123456789,"spec_version":123456789,"stage":"signed_off","status":"running"},"unreviewed_commits":[{"from":"sample","to":"sample"}]}',
        )
        call(
            client.yggdrasil.releases.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_approve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"can_approve":["00000000-0000-0000-0000-000000000000"],"facts":{"models":[{"external":true,"resource":"sample"}],"monthly_credits":-9007199254740993,"resources":[{"id":"sample","kind":"model"}]},"needed":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}],"partial":true,"rules":[{"rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":-123456789}],"subject_hash":"sample","unmet":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}]}',
        )
        call(
            client.yggdrasil.releases.approve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                ApproveChangeRequest,
                '{"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":123456789,"subject_hash":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6/approvals"
            ],
        )

    def test_list_rules(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"can_approve":["00000000-0000-0000-0000-000000000000"],"facts":{"models":[{"external":true,"resource":"sample"}],"monthly_credits":-9007199254740993,"resources":[{"id":"sample","kind":"model"}]},"needed":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}],"partial":true,"rules":[{"rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":-123456789}],"subject_hash":"sample","unmet":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}]}',
        )
        call(
            client.yggdrasil.releases.list_rules,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6/rules"
            ],
        )

    def test_sign_off(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"describe","number":123456789,"title":"sample"}],"check_plans":[{"example":"sample","state":"unwritten","steps":[{"expect_status":-2147483648,"method":"sample","path":"sample"}]}],"checks":[{"content":"sample","path":"sample"}],"contributors":["00000000-0000-0000-0000-000000000000"],"digests":{"alpha":"sample"},"examples":["sample"],"next":{"step":"write_needs","who":[{"kind":"user"}]},"pins":[{"action":"return","at":"2024-03-15T10:30:45.123+02:00","environment":"staging","id":"00000000-0000-0000-0000-000000000000","release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"release":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","patch":-123456789,"spec_version":123456789,"stage":"signed_off","status":"running"},"unreviewed_commits":[{"from":"sample","to":"sample"}]}',
        )
        call(
            client.yggdrasil.releases.sign_off,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SignOffRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6/sign-off"
            ],
        )
