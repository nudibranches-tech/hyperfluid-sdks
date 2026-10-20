# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import ChannelBody

from perseid_mock import call, decode, mock


class AlertingSettingsChannelsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","kind":"slack_webhook","name":"sample","recipients":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.alerting_settings.channels.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","kind":"slack_webhook","name":"sample","recipients":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.alerting_settings.channels.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ChannelBody, '{"kind":"email","name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","kind":"slack_webhook","name":"sample","recipients":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.alerting_settings.channels.update,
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

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.alerting_settings.channels.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_test(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.alerting_settings.channels.test,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6/test"
            ],
        )
