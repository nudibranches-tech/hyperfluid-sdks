# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetThresholdsBody

from perseid_mock import call, decode, mock


class AlertingSettingsThresholdsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}]',
        )
        call(
            client.alerting_settings.thresholds.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}',
        )
        call(
            client.alerting_settings.thresholds.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "signal",
            body=decode(
                SetThresholdsBody,
                '{"critical_pct":-2147483648,"warning_pct":123456789}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}',
        )
        call(
            client.alerting_settings.thresholds.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "signal",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal"
            ],
        )
