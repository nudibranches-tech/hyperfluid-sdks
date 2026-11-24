# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import RegisterRedTeamRepositoryRequest

from perseid_mock import call, decode, mock


class RedTeamRepositoriesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"attested_at":"2024-03-15T10:30:45.123+02:00","attested_by":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","provider":"forgejo","tracked_ref":"sample","url":"sample"}]',
        )
        call(
            client.red_team.repositories.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/repositories"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"attested_at":"2024-03-15T10:30:45.123+02:00","attested_by":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","provider":"forgejo","tracked_ref":"sample","url":"sample"}',
        )
        call(
            client.red_team.repositories.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                RegisterRedTeamRepositoryRequest,
                '{"attestation":false,"provider":"github","tracked_ref":"sample","url":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/repositories"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.red_team.repositories.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_trend(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"points":[{"created_at":"2023-12-31T23:59:59.999-05:30","profile":"deep","run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","scoped":false,"status":"cancelling","trigger":"api"}],"repository_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
        )
        call(
            client.red_team.repositories.retrieve_trend,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6/trend"
            ],
        )
