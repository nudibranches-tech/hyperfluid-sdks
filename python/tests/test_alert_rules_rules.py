# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import AlertRuleBody

from perseid_mock import call, decode, mock


class AlertRulesRulesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"channel_ids":["00000000-0000-0000-0000-000000000000"],"comparator":"gt","created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"for_seconds":2147483647,"id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","panel_id":"sample","resource_kind":"hf_key_value_cache","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.alert_rules.rules.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"channel_ids":["00000000-0000-0000-0000-000000000000"],"comparator":"gt","created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"for_seconds":2147483647,"id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","panel_id":"sample","resource_kind":"hf_key_value_cache","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.alert_rules.rules.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                AlertRuleBody,
                '{"comparator":"gt","panel_id":"sample","resource_kind":"stream_connector","resource_name":"sample","resource_ref":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"channel_ids":["00000000-0000-0000-0000-000000000000"],"comparator":"gt","created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"for_seconds":2147483647,"id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","panel_id":"sample","resource_kind":"hf_key_value_cache","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.alert_rules.rules.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                AlertRuleBody,
                '{"comparator":"gt","panel_id":"sample","resource_kind":"stream_connector","resource_name":"sample","resource_ref":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.alert_rules.rules.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
