# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import AlertRuleBody

from perseid_mock import call, decode, mock


class AlertRulesTest(unittest.TestCase):
    def test_list_organization_alerting_alertable_panels(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"panel_id":"sample","resource_kind":"kafka","title":"sample","unit":"count"}]',
        )
        call(
            client.alert_rules.list_organization_alerting_alertable_panels,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/alertable-panels"
            ],
        )

    def test_list_organization_alerting_rules(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"comparator":"lt","created_at":"2024-03-15T10:30:45.123+02:00","enabled":true,"for_seconds":-2147483648,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","panel_id":"sample","resource_kind":"model","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.alert_rules.list_organization_alerting_rules,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules"
            ],
        )

    def test_create_organization_alerting_rule(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"comparator":"lt","created_at":"2024-03-15T10:30:45.123+02:00","enabled":true,"for_seconds":-2147483648,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","panel_id":"sample","resource_kind":"model","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.alert_rules.create_organization_alerting_rule,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                AlertRuleBody,
                '{"comparator":"lt","panel_id":"sample","resource_kind":"container_app","resource_name":"sample","resource_ref":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules"
            ],
        )

    def test_update_organization_alerting_rule(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"comparator":"lt","created_at":"2024-03-15T10:30:45.123+02:00","enabled":true,"for_seconds":-2147483648,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","panel_id":"sample","resource_kind":"model","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.alert_rules.update_organization_alerting_rule,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                AlertRuleBody,
                '{"comparator":"lt","panel_id":"sample","resource_kind":"container_app","resource_name":"sample","resource_ref":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_organization_alerting_rule(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.alert_rules.delete_organization_alerting_rule,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/rules/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
