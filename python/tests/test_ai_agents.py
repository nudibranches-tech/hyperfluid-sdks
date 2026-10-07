# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateAiAgentRequest,
    UpdateAiAgentRequest,
    AskAiAgentRequest,
)

from perseid_mock import call, decode, mock


class AiAgentsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"budgets":{},"created_at":"2023-12-31T23:59:59.999-05:30","data_sources":[{"data_dock_id":"00000000-0000-0000-0000-000000000000","slug":"sample"}],"desired_state":"Running","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"},"interfaces":["sample"],"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","owner_user_id":"sample","question_set":["sample"],"slug":"sample","status":{"phase":"sample"},"system_prompt":"sample","tools":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}]',
        )
        call(client.ai_agents.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"budgets":{},"created_at":"2023-12-31T23:59:59.999-05:30","data_sources":[{"data_dock_id":"00000000-0000-0000-0000-000000000000","slug":"sample"}],"desired_state":"Running","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"},"interfaces":["sample"],"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","owner_user_id":"sample","question_set":["sample"],"slug":"sample","status":{"phase":"sample"},"system_prompt":"sample","tools":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.ai_agents.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateAiAgentRequest,
                '{"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents"
            ],
        )

    def test_list_capabilities(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"capabilities":[{"capability":"sample","default_enabled":false,"description":"sample","name":"sample","needs_data_source":false,"preamble":"sample","tools":["sample"]}]}',
        )
        call(
            client.ai_agents.list_capabilities,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/capabilities"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"budgets":{},"created_at":"2023-12-31T23:59:59.999-05:30","data_sources":[{"data_dock_id":"00000000-0000-0000-0000-000000000000","slug":"sample"}],"desired_state":"Running","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"},"interfaces":["sample"],"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","owner_user_id":"sample","question_set":["sample"],"slug":"sample","status":{"phase":"sample"},"system_prompt":"sample","tools":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.ai_agents.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.ai_agents.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"budgets":{},"created_at":"2023-12-31T23:59:59.999-05:30","data_sources":[{"data_dock_id":"00000000-0000-0000-0000-000000000000","slug":"sample"}],"desired_state":"Running","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","inference":{"provider":"sample"},"interfaces":["sample"],"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","owner_user_id":"sample","question_set":["sample"],"slug":"sample","status":{"phase":"sample"},"system_prompt":"sample","tools":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.ai_agents.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateAiAgentRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_ask(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"answer":"sample","session_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
        )
        call(
            client.ai_agents.ask,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AskAiAgentRequest, '{"question":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/ask"
            ],
        )

    def test_list_mail_stats(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"enabled":false,"errors":9007199254740993,"ignored_senders":-9007199254740993,"received":-9007199254740993,"replied":9007199254740993}',
        )
        call(
            client.ai_agents.list_mail_stats,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/mail-stats"
            ],
        )

    def test_retrieve_memory(self) -> None:
        client, requests = mock(200, "application/json", "{}")
        call(
            client.ai_agents.retrieve_memory,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/memory"
            ],
        )

    def test_list_sessions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"sessions":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","interface":"sample","last_activity_at":"2024-03-15T10:30:45.123+02:00","turns":9007199254740993}]}',
        )
        call(
            client.ai_agents.list_sessions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions"
            ],
        )

    def test_retrieve_session(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"turns":[{"content":"sample","created_at":"2023-12-31T23:59:59.999-05:30","role":"sample"}]}',
        )
        call(
            client.ai_agents.retrieve_session,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_session(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.ai_agents.delete_session,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
