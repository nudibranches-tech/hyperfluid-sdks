# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import UpdatePermissionPolicyRequest

from perseid_mock import call, decode, mock


class DevWorkstationsAgentChatPermissionPolicyTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allow_all":false,"preset":"default","tools":[{"action":"deny","tool":"sample"}]}',
        )
        call(
            client.dev_workstations_agent_chat.permission_policy.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allow_all":false,"preset":"default","tools":[{"action":"deny","tool":"sample"}]}',
        )
        call(
            client.dev_workstations_agent_chat.permission_policy.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdatePermissionPolicyRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy"
            ],
        )

    def test_reset_session(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_agent_chat.permission_policy.reset_session,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy/reset-session"
            ],
        )
