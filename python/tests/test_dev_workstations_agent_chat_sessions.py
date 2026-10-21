# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateSessionRequest, PermissionReplyRequest

from perseid_mock import call, decode, mock


class DevWorkstationsAgentChatSessionsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"sample","id":"sample","title":"sample"}]',
        )
        call(
            client.dev_workstations_agent_chat.sessions.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200, "application/json", '{"catalog_id":"sample","id":"sample"}'
        )
        call(
            client.dev_workstations_agent_chat.sessions.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateSessionRequest, '{"catalog_id":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.sessions.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid"
            ],
        )

    def test_abort(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.sessions.abort,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/abort"
            ],
        )

    def test_compact(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.sessions.compact,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/compact"
            ],
        )

    def test_reply_permission(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.sessions.reply_permission,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
            "rid",
            body=decode(PermissionReplyRequest, '{"reply":"once"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/permissions/rid/reply"
            ],
        )
