# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import PostMessageRequest

from perseid_mock import call, decode, mock


class DevWorkstationsAgentChatSessionsMessagesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"completed":false,"content":"sample","created_at":"sample","id":"sample","parts":[{"kind":"text","text":"sample"}],"role":"assistant","session_id":"sample"}]',
        )
        call(
            client.dev_workstations_agent_chat.sessions.messages.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.sessions.messages.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
            body=decode(PostMessageRequest, '{"content":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages"
            ],
        )

    def test_retrieve_part_content(self) -> None:
        client, requests = mock(200, "application/octet-stream", "sample")
        with call(
            client.dev_workstations_agent_chat.sessions.messages.retrieve_part_content,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
            "mid",
            "pid",
        ) as response:
            self.assertEqual(response.read(), b"sample")
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages/mid/parts/pid/content"
            ],
        )
