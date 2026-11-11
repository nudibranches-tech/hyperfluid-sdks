# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetManagedPostgresqlExtensionsRequestBody

from perseid_mock import call, decode, mock


class ManagedPostgreSqLsManagedPostgresqlsExtensionsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"engine":"sample","extensions":[{"available":false,"category":"sample","depends_on":["sample"],"description":"sample","name":"sample","network_egress":true,"requires_restart":true}],"uncatalogued":[{"name":"sample","phase":"absent"}]}',
        )
        call(
            client.managed_postgre_sq_ls.managed_postgresqls.extensions.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/extensions"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.managed_postgre_sq_ls.managed_postgresqls.extensions.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                SetManagedPostgresqlExtensionsRequestBody,
                '{"extensions":[{"name":"sample"}]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/extensions"
            ],
        )
