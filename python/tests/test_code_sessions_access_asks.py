# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    FileCodeAccessAskRequest,
    AcknowledgeCodeAccessAsksRequest,
    ApproveCodeAccessAskRequest,
    DenyCodeAccessAskRequest,
)

from perseid_mock import call, decode, mock


class CodeSessionsAccessAsksTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2024-03-15T10:30:45.123+02:00","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","permission":"sample","reason":"sample","session_id":"00000000-0000-0000-0000-000000000000","state":"granted"}]',
        )
        call(
            client.code.sessions.access_asks.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/access-asks"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2024-03-15T10:30:45.123+02:00","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","permission":"sample","reason":"sample","session_id":"00000000-0000-0000-0000-000000000000","state":"granted"}]',
        )
        call(
            client.code.sessions.access_asks.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                FileCodeAccessAskRequest,
                '{"permissions":[{"permission":"sample"}],"reason":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/access-asks"
            ],
        )

    def test_acknowledge(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.code.sessions.access_asks.acknowledge,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                AcknowledgeCodeAccessAsksRequest,
                '{"resume_ids":["00000000-0000-0000-0000-000000000000"]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/access-asks/acknowledge"
            ],
        )

    def test_approve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","permission":"sample","reason":"sample","session_id":"00000000-0000-0000-0000-000000000000","state":"granted"}',
        )
        call(
            client.code.sessions.access_asks.approve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ApproveCodeAccessAskRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/access-asks/3fa85f64-5717-4562-b3fc-2c963f66afa6/approve"
            ],
        )

    def test_deny(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","permission":"sample","reason":"sample","session_id":"00000000-0000-0000-0000-000000000000","state":"granted"}',
        )
        call(
            client.code.sessions.access_asks.deny,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(DenyCodeAccessAskRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/access-asks/3fa85f64-5717-4562-b3fc-2c963f66afa6/deny"
            ],
        )
