# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class DevWorkstationsAgentChatFilesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200, "application/json", '[{"name":"sample","path":"sample"}]'
        )
        call(
            client.dev_workstations_agent_chat.files.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/files"
            ],
        )
