# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateManagedPostgresqlBackupCrdRequestBody

from perseid_mock import call, decode, mock


class ManagedPostgresqlBackupsTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","method":"sample","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","origin":"scheduled","phase":"sample","slug":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.managed_postgresql_backups.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-backups/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_crd(self) -> None:
        client, requests = mock(
            200, "application/json", '{"cluster_name":"sample","method":"sample"}'
        )
        call(
            client.managed_postgresql_backups.retrieve_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-backups/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.managed_postgresql_backups.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-backups/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_list_organization_managed_postgresql_backups(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","method":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","origin":"scheduled","phase":"sample","slug":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.managed_postgresql_backups.list_organization_managed_postgresql_backups,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/backups"
            ],
        )

    def test_create_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","method":"sample","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","origin":"scheduled","phase":"sample","slug":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.managed_postgresql_backups.create_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateManagedPostgresqlBackupCrdRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/backups/crd"
            ],
        )
