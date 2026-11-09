# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateManagedPostgresqlCrdRequestBody

from perseid_mock import call, decode, mock


class ManagedPostgreSqLsHarborsManagedPostgresqlsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"backup_policy":"sample","backup_schedule_suspend":true,"configuration":"sample","created_at":"2024-03-15T10:30:45.123+02:00","database_name":"sample","engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","instances":2147483647,"name":"sample","node_tier":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ready_instances":-2147483648,"slug":"sample","storage_size":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}]',
        )
        call(
            client.managed_postgre_sq_ls.harbors.managed_postgresqls.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls"
            ],
        )

    def test_create_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"backup_policy":"sample","backup_schedule_suspend":true,"configuration":"sample","created_at":"2024-03-15T10:30:45.123+02:00","database_name":"sample","engine":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","instances":2147483647,"name":"sample","node_tier":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ready_instances":-2147483648,"slug":"sample","storage_size":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}',
        )
        call(
            client.managed_postgre_sq_ls.harbors.managed_postgresqls.create_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateManagedPostgresqlCrdRequestBody,
                '{"database_name":"sample","name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/crd"
            ],
        )
