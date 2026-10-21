# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class OrgsDataDocksTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"description":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","host":"sample","id":"00000000-0000-0000-0000-000000000000","kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"name":"sample","port":-2147483648,"refresh_interval":-2147483648,"service_account_id":"sample","service_account_secret":"sample","slug":"sample","status":"Offline","token_issuer_endpoint":"sample"}]',
        )
        call(client.orgs.data_docks.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks"],
        )

    def test_refresh(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"message":"sample","refreshed_count":123456789,"total_count":-2147483648}',
        )
        call(
            client.orgs.data_docks.refresh, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks/refresh"
            ],
        )
