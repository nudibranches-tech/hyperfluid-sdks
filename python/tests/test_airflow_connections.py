# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class AirflowConnectionsTest(unittest.TestCase):
    def test_list_organization_airflow_foreign_connections(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"connections":[{"conn_id":"sample","conn_type":"sample","reachability":"disabled_by_rule"}],"truncated":false}',
        )
        call(
            client.airflow_connections.list_organization_airflow_foreign_connections,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/foreign-connections"
            ],
        )
