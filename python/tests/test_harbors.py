# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    EnableSqlEngineRequest,
    EnvironmentGovernance,
    SetHarborNetworkIsolationRequest,
)

from perseid_mock import call, decode, mock


class HarborsTest(unittest.TestCase):
    def test_list_data_docks(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","host":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","port":123456789,"refresh_interval":-2147483648,"slug":"sample","status":"Deleting"}]',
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

    def test_list_organization_environments_directory(self) -> None:
        client, requests = mock(
            200, "application/json", '[{"name":"sample","slug":"sample"}]'
        )
        call(
            client.harbors.list_organization_environments_directory,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/environments/directory"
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

    def test_retrieve_governance(self) -> None:
        client, requests = mock(200, "application/json", '{"discoverable":true}')
        call(
            client.harbors.retrieve_governance,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/governance"
            ],
        )

    def test_update_governance(self) -> None:
        client, requests = mock(200, "application/json", '{"discoverable":true}')
        call(
            client.harbors.update_governance,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(EnvironmentGovernance, '{"discoverable":true}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/governance"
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

    def test_update_network_isolation(self) -> None:
        client, requests = mock(
            200, "application/json", '{"network_isolation":"strict"}'
        )
        call(
            client.harbors.update_network_isolation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                SetHarborNetworkIsolationRequest, '{"network_isolation":"strict"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-isolation"
            ],
        )
