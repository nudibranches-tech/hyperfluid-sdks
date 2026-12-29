# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import InstantiateAlertRuleTemplateBody

from perseid_mock import call, decode, mock


class AlertRuleTemplatesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"templates":[{"comparator":"lt","default_for_seconds":2147483647,"description":"sample","id":"sample","panel_id":"sample","resource_kind":"github_runner_pool","title":"sample"}]}',
        )
        call(
            client.alert_rule_templates.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alert-rule-templates"
            ],
        )

    def test_instantiate(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"channel_ids":["00000000-0000-0000-0000-000000000000"],"comparator":"gt","created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"for_seconds":2147483647,"id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","panel_id":"sample","resource_kind":"hf_key_value_cache","resource_name":"sample","resource_ref":"sample","state":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.alert_rule_templates.instantiate,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "template_id",
            body=decode(InstantiateAlertRuleTemplateBody, '{"resource_ref":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alert-rule-templates/template_id/instantiate"
            ],
        )
