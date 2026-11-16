# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import AiAgentWidgetConfig

from perseid_mock import call, decode, mock


class AiAgentsWidgetTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}',
        )
        call(
            client.ai_agents.widget.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget"
            ],
        )

    def test_enable(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}',
        )
        call(
            client.ai_agents.widget.enable,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AiAgentWidgetConfig, '{"privacy_url":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}',
        )
        call(
            client.ai_agents.widget.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AiAgentWidgetConfig, '{"privacy_url":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget"
            ],
        )

    def test_disable(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}',
        )
        call(
            client.ai_agents.widget.disable,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget/disable"
            ],
        )

    def test_rotate(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"effective_max_question_length":123456789,"enabled":false,"phase":"AgentStopped","warnings":["sample"]}',
        )
        call(
            client.ai_agents.widget.rotate,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget/rotate"
            ],
        )
