# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class AlertingSettingsTest(unittest.TestCase):
    def test_list_organization_alerting_events(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"fired_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resource_id":"sample","resource_name":"sample","severity":"sample","signal":"sample","status":"sample","value_pct":0.1}]',
        )
        call(
            client.alerting_settings.list_organization_alerting_events,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/events"
            ],
        )
