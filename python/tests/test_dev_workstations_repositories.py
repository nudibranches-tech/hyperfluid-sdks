# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import WorkstationRepositoryInput

from perseid_mock import call, decode, mock


class DevWorkstationsRepositoriesTest(unittest.TestCase):
    def test_list_dev_workstation_repositories(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}]',
        )
        call(
            client.dev_workstations_repositories.list_dev_workstation_repositories,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"
            ],
        )

    def test_create_dev_workstation_repository(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"cloned":false,"repository":{"dir":"sample","is_primary":true,"provider":"sample","repo_ref":"sample","url":"sample"}}',
        )
        call(
            client.dev_workstations_repositories.create_dev_workstation_repository,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(WorkstationRepositoryInput, '{"url":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"
            ],
        )

    def test_delete_dev_workstation_repository(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_repositories.delete_dev_workstation_repository,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
