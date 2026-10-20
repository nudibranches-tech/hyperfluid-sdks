# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import QuestionReplyRequest

from perseid_mock import call, decode, mock


class DevWorkstationsAgentChatQuestionsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"id":"sample","questions":[{"custom":false,"header":"sample","multiple":true,"options":[{"description":"sample","label":"sample"}],"question":"sample"}],"session_id":"sample"}]',
        )
        call(
            client.dev_workstations_agent_chat.questions.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions"
            ],
        )

    def test_reject(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.questions.reject,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "rid",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reject"
            ],
        )

    def test_reply(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.questions.reply,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "rid",
            body=decode(QuestionReplyRequest, '{"answers":[["sample"]]}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reply"
            ],
        )
