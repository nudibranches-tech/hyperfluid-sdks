# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SessionWorkspaceRequest

from perseid_mock import call, decode, mock


class DevWorkstationsAgentChatWorkspacesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"branches":["sample"],"current_branch":"sample","worktrees":[{"branch":"sample","is_main":false,"path":"sample"}]}',
        )
        call(
            client.dev_workstations_agent_chat.workspaces.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces"
            ],
        )

    def test_prepare(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"branch":"sample","directory":"sample","repo":"sample","worktree":true}',
        )
        call(
            client.dev_workstations_agent_chat.workspaces.prepare,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SessionWorkspaceRequest, '{"mode":"branch","repo":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces/prepare"
            ],
        )
