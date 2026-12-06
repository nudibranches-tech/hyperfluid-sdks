# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateLogInvestigationRequest,
    LogInvestigationFeedbackRequest,
    FollowUpLogInvestigationRequest,
    SteerLogInvestigationRequest,
)

from perseid_mock import call, decode, mock


class LogInvestigationsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"waiting_for_session","steps_total":123456789,"subject":{"id":"sample","kind":"sample","name":"sample"}}]',
        )
        call(
            client.log_investigations.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","elapsed_ms":9007199254740993,"events":[{"kind":"run_status","elapsed_ms":9007199254740993,"status":"paused","step":-2147483648,"steps_max":-123456789,"tokens_max":9007199254740993,"tokens_used":9007199254740993,"turn":123456789}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","lines":[{"message":"sample","ts":"2024-03-15T10:30:45.123+02:00"}],"masked":{"by_kind":{"alpha":2147483647},"total":2147483647},"model":"sample","status":"finished","step":-123456789,"steps_max":-2147483648,"subject":{"id":"sample","kind":"sample","name":"sample"},"tokens_max":9007199254740993,"tokens_used":9007199254740993,"turn":123456789,"view":{"end":"2023-12-31T23:59:59.999-05:30","start":"2023-12-31T23:59:59.999-05:30"}}',
        )
        call(
            client.log_investigations.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateLogInvestigationRequest,
                '{"lines":[{"message":"sample","ts":"2023-12-31T23:59:59.999-05:30"}],"subject":{"kind":"container_app","id":"00000000-0000-0000-0000-000000000000"},"view":{"end":"2024-03-15T10:30:45.123+02:00","start":"2023-12-31T23:59:59.999-05:30"}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations"
            ],
        )

    def test_delete_all(self) -> None:
        client, requests = mock(
            200, "application/json", '{"deleted":-9007199254740993}'
        )
        call(
            client.log_investigations.delete_all,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","elapsed_ms":9007199254740993,"events":[{"kind":"run_status","elapsed_ms":9007199254740993,"status":"paused","step":-2147483648,"steps_max":-123456789,"tokens_max":9007199254740993,"tokens_used":9007199254740993,"turn":123456789}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","lines":[{"message":"sample","ts":"2024-03-15T10:30:45.123+02:00"}],"masked":{"by_kind":{"alpha":2147483647},"total":2147483647},"model":"sample","status":"finished","step":-123456789,"steps_max":-2147483648,"subject":{"id":"sample","kind":"sample","name":"sample"},"tokens_max":9007199254740993,"tokens_used":9007199254740993,"turn":123456789,"view":{"end":"2023-12-31T23:59:59.999-05:30","start":"2023-12-31T23:59:59.999-05:30"}}',
        )
        call(
            client.log_investigations.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.log_investigations.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_credential(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.log_investigations.credential,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/credential"
            ],
        )

    def test_list_events(self) -> None:
        client, requests = mock(
            200,
            "text/event-stream",
            'data: {"kind":"run_status","elapsed_ms":-9007199254740993,"status":"finished","step":2147483647,"steps_max":-123456789,"tokens_max":9007199254740993,"tokens_used":-9007199254740993,"turn":2147483647}\n\n',
        )
        for _ in call(
            client.log_investigations.list_events,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        ):
            pass
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"
            ],
        )

    def test_feedback(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.log_investigations.feedback,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(LogInvestigationFeedbackRequest, '{"useful":false}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/feedback"
            ],
        )

    def test_create_follow_up(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.log_investigations.create_follow_up,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(FollowUpLogInvestigationRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/follow-ups"
            ],
        )

    def test_steer(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.log_investigations.steer,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SteerLogInvestigationRequest, '{"message":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/steer"
            ],
        )

    def test_stop(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.log_investigations.stop,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/log-investigations/3fa85f64-5717-4562-b3fc-2c963f66afa6/stop"
            ],
        )
