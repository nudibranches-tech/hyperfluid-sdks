# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    UpdatePermissionPolicyRequest,
    QuestionReplyRequest,
    CreateSessionRequest,
    PostMessageRequest,
    PermissionReplyRequest,
    SessionWorkspaceRequest,
)

from perseid_mock import call, decode, mock


class DevWorkstationsAgentChatTest(unittest.TestCase):
    def test_list_dev_workstation_agent_catalog(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"default_system_prompt":"sample","description":"sample","id":"sample","layout":"sample","name":"sample"}]',
        )
        call(
            client.dev_workstations_agent_chat.list_dev_workstation_agent_catalog,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/catalog"
            ],
        )

    def test_list_dev_workstation_agent_files(self) -> None:
        client, requests = mock(
            200, "application/json", '[{"name":"sample","path":"sample"}]'
        )
        call(
            client.dev_workstations_agent_chat.list_dev_workstation_agent_files,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/files"
            ],
        )

    def test_list_dev_workstation_agent_models(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"id":"sample","label":"sample","provider":"sample"}]',
        )
        call(
            client.dev_workstations_agent_chat.list_dev_workstation_agent_models,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/models"
            ],
        )

    def test_list_dev_workstation_agent_modes(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"description":"sample","mode":"sample","name":"sample"}]',
        )
        call(
            client.dev_workstations_agent_chat.list_dev_workstation_agent_modes,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/modes"
            ],
        )

    def test_retrieve_dev_workstation_agent_permission_policy(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allow_all":false,"preset":"default","tools":[{"action":"deny","tool":"sample"}]}',
        )
        call(
            client.dev_workstations_agent_chat.retrieve_dev_workstation_agent_permission_policy,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy"
            ],
        )

    def test_update_dev_workstation_agent_permission_policy(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allow_all":false,"preset":"default","tools":[{"action":"deny","tool":"sample"}]}',
        )
        call(
            client.dev_workstations_agent_chat.update_dev_workstation_agent_permission_policy,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdatePermissionPolicyRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy"
            ],
        )

    def test_agent_permission_policy_reset_session_dev_workstation(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.agent_permission_policy_reset_session_dev_workstation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy/reset-session"
            ],
        )

    def test_list_dev_workstation_agent_permissions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"action":"sample","id":"sample","resources":["sample"],"session_id":"sample"}]',
        )
        call(
            client.dev_workstations_agent_chat.list_dev_workstation_agent_permissions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permissions"
            ],
        )

    def test_list_dev_workstation_agent_questions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"id":"sample","questions":[{"custom":false,"header":"sample","multiple":true,"options":[{"description":"sample","label":"sample"}],"question":"sample"}],"session_id":"sample"}]',
        )
        call(
            client.dev_workstations_agent_chat.list_dev_workstation_agent_questions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions"
            ],
        )

    def test_reject_dev_workstation_agent_question(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.reject_dev_workstation_agent_question,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "rid",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reject"
            ],
        )

    def test_reply_dev_workstation_agent_question(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.reply_dev_workstation_agent_question,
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

    def test_list_dev_workstation_agent_sessions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"sample","id":"sample","title":"sample"}]',
        )
        call(
            client.dev_workstations_agent_chat.list_dev_workstation_agent_sessions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions"
            ],
        )

    def test_create_dev_workstation_agent_session(self) -> None:
        client, requests = mock(
            200, "application/json", '{"catalog_id":"sample","id":"sample"}'
        )
        call(
            client.dev_workstations_agent_chat.create_dev_workstation_agent_session,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateSessionRequest, '{"catalog_id":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions"
            ],
        )

    def test_delete_dev_workstation_agent_session(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.delete_dev_workstation_agent_session,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid"
            ],
        )

    def test_abort_dev_workstation_agent_session(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.abort_dev_workstation_agent_session,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/abort"
            ],
        )

    def test_compact_dev_workstation_agent_session(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.compact_dev_workstation_agent_session,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/compact"
            ],
        )

    def test_list_dev_workstation_agent_session_messages(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"completed":false,"content":"sample","created_at":"sample","id":"sample","parts":[{"kind":"text","text":"sample"}],"role":"user","session_id":"sample"}]',
        )
        call(
            client.dev_workstations_agent_chat.list_dev_workstation_agent_session_messages,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages"
            ],
        )

    def test_create_dev_workstation_agent_session_message(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.create_dev_workstation_agent_session_message,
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

    def test_retrieve_dev_workstation_agent_session_message_part_content(self) -> None:
        client, requests = mock(200, "application/octet-stream", "sample")
        call(
            client.dev_workstations_agent_chat.retrieve_dev_workstation_agent_session_message_part_content,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
            "mid",
            "pid",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages/mid/parts/pid/content"
            ],
        )

    def test_reply_dev_workstation_agent_session_permission(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.reply_dev_workstation_agent_session_permission,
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

    def test_list_dev_workstation_agent_workspaces(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"branches":["sample"],"current_branch":"sample","worktrees":[{"branch":"sample","is_main":false,"path":"sample"}]}',
        )
        call(
            client.dev_workstations_agent_chat.list_dev_workstation_agent_workspaces,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces"
            ],
        )

    def test_agent_workspaces_prepare_dev_workstation(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"branch":"sample","directory":"sample","repo":"sample","worktree":true}',
        )
        call(
            client.dev_workstations_agent_chat.agent_workspaces_prepare_dev_workstation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SessionWorkspaceRequest, '{"mode":"branch","repo":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces/prepare"
            ],
        )
