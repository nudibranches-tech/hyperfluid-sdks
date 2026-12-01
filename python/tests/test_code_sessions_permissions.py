# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import PermissionReplyRequest

from perseid_mock import call, decode, mock


class CodeSessionsPermissionsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"action":"sample","id":"sample","resources":["sample"],"session_id":"sample"}]',
        )
        call(
            client.code.sessions.permissions.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions"
            ],
        )

    def test_reply(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.code.sessions.permissions.reply,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "rid",
            body=decode(PermissionReplyRequest, '{"reply":"once"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions/rid/reply"
            ],
        )
