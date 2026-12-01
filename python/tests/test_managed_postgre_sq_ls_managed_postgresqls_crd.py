# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import PatchManagedPostgresqlCrdRequestBody

from perseid_mock import call, decode, mock


class ManagedPostgreSqLsManagedPostgresqlsCrdTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"enable_superuser_access":true,"engine":"sample","expose_to_internet":true,"has_backup":false,"has_backup_target":true,"has_pooler":false,"instances":2147483647,"platform_placed":false,"storage_size":"sample","version":"sample"}',
        )
        call(
            client.managed_postgre_sq_ls.managed_postgresqls.crd.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.managed_postgre_sq_ls.managed_postgresqls.crd.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.managed_postgre_sq_ls.managed_postgresqls.crd.update,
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

    def test_restart(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.managed_postgre_sq_ls.managed_postgresqls.crd.restart,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd/restart"
            ],
        )
