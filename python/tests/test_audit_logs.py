# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class AuditLogsTest(unittest.TestCase):
    def test_get_audit_log_handler(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"actor_kind":"unknown","columns_accessed":["sample"],"event_type":"sample","id":"sample","kind":"event","oauth_id":"sample","resources":["sample"],"timestamp":"2023-12-31T23:59:59.999-05:30"}],"meta":{"current_page":-123456789,"first_page":-123456789,"first_page_url":"sample","last_page":123456789,"last_page_url":"sample","next_page":123456789,"per_page":2147483647,"total":123456789}}',
        )
        call(
            client.audit_logs.get_audit_log_handler,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log"],
        )

    def test_retrieve_freshness(self) -> None:
        client, requests = mock(200, "application/json", "{}")
        call(
            client.audit_logs.retrieve_freshness,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log/freshness"
            ],
        )

    def test_retrieve_live(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"actor_kind":"service_account","created_at":"2023-12-31T23:59:59.999-05:30","event":{"type":"data_dock_opa_evaluation","data":{"decision_id":"sample","labels":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"path":"sample","requested_by":"sample","timestamp":"sample"}},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","oauth_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","original_timestamp":"2024-03-15T10:30:45.123+02:00"}]}',
        )
        call(
            client.audit_logs.retrieve_live,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-log/live"],
        )

    def test_list_security_decisions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"logs":[{"decision":"sample","evaluated_switches":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"operation":"sample","resource_path":"sample","resource_type":"sample","user_context":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"user_id":"sample"}]}',
        )
        call(
            client.audit_logs.list_security_decisions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit-logs/security-decisions"
            ],
        )
