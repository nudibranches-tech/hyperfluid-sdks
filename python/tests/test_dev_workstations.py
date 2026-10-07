# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateDevWorkstationRequest,
    UpdateDevWorkstationRequest,
    UpdateDevWorkstationNetworkRequest,
    UpdateWorkstationSkillRegistriesRequest,
    RenameTerminalRequest,
)

from perseid_mock import call, decode, mock


class DevWorkstationsTest(unittest.TestCase):
    def test_list_dev_workstations(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}]',
        )
        call(client.dev_workstations.list_dev_workstations)
        self.assertEqual(requests, ["GET /api/dev/workstations"])

    def test_create_dev_workstation(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}',
        )
        call(
            client.dev_workstations.create_dev_workstation,
            body=decode(
                CreateDevWorkstationRequest,
                '{"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","repo_url":"sample"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/dev/workstations"])

    def test_retrieve_dev_workstation(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}',
        )
        call(
            client.dev_workstations.retrieve_dev_workstation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests, ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
        )

    def test_delete_dev_workstation(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations.delete_dev_workstation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_update_dev_workstation(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_user_id":"sample","preview_ports":[123456789],"repo_ref":"sample","repo_url":"sample","repositories":[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}],"status":{"phase":"sample"}}',
        )
        call(
            client.dev_workstations.update_dev_workstation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateDevWorkstationRequest, "{}"),
        )
        self.assertEqual(
            requests,
            ["PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_retrieve_dev_workstation_egress(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"effective_fqdns":["sample"],"network":{"allowlists":["sample"],"egress_profile":"sample","extra_fqdns":["sample"],"llm_providers":["sample"]},"pending":false}',
        )
        call(
            client.dev_workstations.retrieve_dev_workstation_egress,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress"],
        )

    def test_update_dev_workstation_network(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"effective_fqdns":["sample"],"network":{"allowlists":["sample"],"egress_profile":"sample","extra_fqdns":["sample"],"llm_providers":["sample"]},"pending":false}',
        )
        call(
            client.dev_workstations.update_dev_workstation_network,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateDevWorkstationNetworkRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/network"
            ],
        )

    def test_list_dev_workstation_skill_registries(self) -> None:
        client, requests = mock(
            200, "application/json", '{"skill_registries":[{"name":"sample"}]}'
        )
        call(
            client.dev_workstations.list_dev_workstation_skill_registries,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries"
            ],
        )

    def test_update_dev_workstation_skill_registries(self) -> None:
        client, requests = mock(
            200, "application/json", '{"skill_registries":[{"name":"sample"}]}'
        )
        call(
            client.dev_workstations.update_dev_workstation_skill_registries,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                UpdateWorkstationSkillRegistriesRequest,
                '{"skill_registries":[{"name":"sample"}]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/skill-registries"
            ],
        )

    def test_list_dev_workstation_terminals(self) -> None:
        client, requests = mock(200, "application/json", '["sample"]')
        call(
            client.dev_workstations.list_dev_workstation_terminals,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals"
            ],
        )

    def test_delete_dev_workstation_terminal(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations.delete_dev_workstation_terminal,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name"
            ],
        )

    def test_update_dev_workstation_terminal(self) -> None:
        client, requests = mock(200, "application/json", '["sample"]')
        call(
            client.dev_workstations.update_dev_workstation_terminal,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(RenameTerminalRequest, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name"
            ],
        )
