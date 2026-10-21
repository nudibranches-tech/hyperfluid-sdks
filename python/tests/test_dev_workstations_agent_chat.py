# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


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
