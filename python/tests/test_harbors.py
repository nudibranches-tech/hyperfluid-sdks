# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import EnableSqlEngineRequest, CreateHarborCrdRequestBody

from perseid_mock import call, decode, mock


class HarborsTest(unittest.TestCase):
    def test_list_data_docks(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","host":"sample","id":"00000000-0000-0000-0000-000000000000","name":"sample","port":-123456789,"refresh_interval":123456789,"slug":"sample","status":"Online"}]',
        )
        call(
            client.harbors.list_data_docks, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks"],
        )

    def test_enable_sql_engine(self) -> None:
        client, requests = mock(200, "application/json", '{"data_dock_slug":"sample"}')
        call(
            client.harbors.enable_sql_engine,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(EnableSqlEngineRequest, '{"name":"sample","slug":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql-engine/enable"
            ],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"id":"00000000-0000-0000-0000-000000000000","name":"sample","namespace":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample"}]',
        )
        call(client.harbors.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors"],
        )

    def test_create_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"id":"00000000-0000-0000-0000-000000000000","name":"sample","namespace":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample"}',
        )
        call(
            client.harbors.create_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateHarborCrdRequestBody, '{"name":"sample","slug":"sample"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/crd"
            ],
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.harbors.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "harbor_slug",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/crd/harbor_slug"
            ],
        )

    def test_retrieve_network_isolation(self) -> None:
        client, requests = mock(
            200, "application/json", '{"network_isolation":"strict"}'
        )
        call(
            client.harbors.retrieve_network_isolation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-isolation"
            ],
        )
