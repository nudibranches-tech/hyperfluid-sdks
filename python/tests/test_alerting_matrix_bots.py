# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import MatrixBotBody

from perseid_mock import call, decode, mock


class AlertingMatrixBotsTest(unittest.TestCase):
    def test_list_organization_alerting_matrix_bots(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}]',
        )
        call(
            client.alerting_matrix_bots.list_organization_alerting_matrix_bots,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots"
            ],
        )

    def test_create_organization_alerting_matrix_bot(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}',
        )
        call(
            client.alerting_matrix_bots.create_organization_alerting_matrix_bot,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                MatrixBotBody,
                '{"name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","user_id":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots"
            ],
        )

    def test_retrieve_organization_alerting_matrix_bot(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}',
        )
        call(
            client.alerting_matrix_bots.retrieve_organization_alerting_matrix_bot,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_organization_alerting_matrix_bot(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}',
        )
        call(
            client.alerting_matrix_bots.update_organization_alerting_matrix_bot,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                MatrixBotBody,
                '{"name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","user_id":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_organization_alerting_matrix_bot(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.alerting_matrix_bots.delete_organization_alerting_matrix_bot,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_relogin_organization_alerting_matrix_bot(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allow_unencrypted_rooms":false,"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","password_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","preset":"generic","recovery_key_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":{"phase":"unknown","relogin_pending":false,"relogin_required":true,"rooms":[{"room_id":"sample","state":"joined"}]},"updated_at":"2024-03-15T10:30:45.123+02:00","user_id":"sample"}',
        )
        call(
            client.alerting_matrix_bots.relogin_organization_alerting_matrix_bot,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/matrix-bots/3fa85f64-5717-4562-b3fc-2c963f66afa6/relogin"
            ],
        )
