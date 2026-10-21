# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class DevWorkstationsScmTest(unittest.TestCase):
    def test_list_dev_scm_repositories(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"clone_url":"sample","default_branch":"sample","full_name":"sample","html_url":"sample","private":true,"updated_at":"sample"}]',
        )
        call(
            client.dev_workstations_scm.list_dev_scm_repositories,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/dev/scm/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"],
        )

    def test_list_scm_repositories(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"clone_url":"sample","default_branch":"sample","full_name":"sample","html_url":"sample","private":true,"updated_at":"sample"}]',
        )
        call(
            client.dev_workstations_scm.list_scm_repositories,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/scm/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"],
        )
