# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetBindingsBody, ChannelBody, SetThresholdsBody

from perseid_mock import call, decode, mock


class AlertingSettingsTest(unittest.TestCase):
    def test_list_organization_alerting_bindings(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"channel_ids":["00000000-0000-0000-0000-000000000000"],"signal":"sample"}]',
        )
        call(
            client.alerting_settings.list_organization_alerting_bindings,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings"
            ],
        )

    def test_update_organization_alerting_binding(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.alerting_settings.update_organization_alerting_binding,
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

    def test_list_organization_alerting_channels(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","kind":"slack_webhook","name":"sample","recipients":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.alerting_settings.list_organization_alerting_channels,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels"
            ],
        )

    def test_create_organization_alerting_channel(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","kind":"slack_webhook","name":"sample","recipients":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.alerting_settings.create_organization_alerting_channel,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ChannelBody, '{"kind":"email","name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels"
            ],
        )

    def test_update_organization_alerting_channel(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","kind":"slack_webhook","name":"sample","recipients":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.alerting_settings.update_organization_alerting_channel,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ChannelBody, '{"kind":"email","name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_organization_alerting_channel(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.alerting_settings.delete_organization_alerting_channel,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_test_organization_alerting_channel(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.alerting_settings.test_organization_alerting_channel,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6/test"
            ],
        )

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

    def test_list_organization_alerting_thresholds(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}]',
        )
        call(
            client.alerting_settings.list_organization_alerting_thresholds,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds"
            ],
        )

    def test_update_organization_alerting_threshold(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}',
        )
        call(
            client.alerting_settings.update_organization_alerting_threshold,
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

    def test_delete_organization_alerting_threshold(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}',
        )
        call(
            client.alerting_settings.delete_organization_alerting_threshold,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "signal",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal"
            ],
        )
