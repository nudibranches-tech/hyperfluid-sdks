# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class AuditLogsSecurityDecisionsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"logs":[{"decision":"sample","evaluated_switches":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"operation":"sample","resource_path":"sample","resource_type":"sample","user_context":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"user_id":"sample"}]}',
        )
        call(
            client.audit_logs.security_decisions.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-logs/security-decisions"
            ],
        )
