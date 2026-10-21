# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetBindingsBody

from perseid_mock import call, decode, mock


class AlertingSettingsBindingsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"channel_ids":["00000000-0000-0000-0000-000000000000"],"signal":"sample"}]',
        )
        call(
            client.alerting_settings.bindings.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.alerting_settings.bindings.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "signal",
            body=decode(
                SetBindingsBody,
                '{"channel_ids":["00000000-0000-0000-0000-000000000000"]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings/signal"
            ],
        )
