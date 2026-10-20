# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class AlertRulesTest(unittest.TestCase):
    def test_list_organization_alerting_alertable_panels(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"panel_id":"sample","resource_kind":"postgres","title":"sample","unit":"count"}]',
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
