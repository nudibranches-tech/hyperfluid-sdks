# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import PatchManagedPostgresqlCrdRequestBody

from perseid_mock import call, decode, mock


class ManagedPostgreSqLsManagedPostgresqlsTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"backup_policy":"sample","backup_schedule_suspend":true,"configuration":"sample","created_at":"2024-03-15T10:30:45.123+02:00","database_name":"sample","engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","instances":2147483647,"name":"sample","node_tier":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ready_instances":-2147483648,"slug":"sample","storage_size":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}',
        )
        call(
            client.managed_postgre_sq_ls.managed_postgresqls.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"enable_superuser_access":false,"engine":"sample","expose_to_internet":false,"has_backup":true,"has_backup_target":false,"has_pooler":true,"instances":-123456789,"platform_placed":false,"storage_size":"sample","version":"sample"}',
        )
        call(
            client.managed_postgre_sq_ls.managed_postgresqls.retrieve_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.managed_postgre_sq_ls.managed_postgresqls.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_update_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.managed_postgre_sq_ls.managed_postgresqls.update_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PatchManagedPostgresqlCrdRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_list_logs(self) -> None:
        client, requests = mock(200, "text/event-stream", "data: sample\n\n")
        for _ in call(
            client.managed_postgre_sq_ls.managed_postgresqls.list_logs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        ):
            pass
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"
            ],
        )
