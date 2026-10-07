# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateAirflowConnectionRequest,
    PatchAirflowConnectionRequest,
)

from perseid_mock import call, decode, mock


class AirflowConnectionsTest(unittest.TestCase):
    def test_list_organization_airflow_connections(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"airflow_name":"sample","collision":true,"conditions":[{"status":"sample","type_":"sample"}],"conn_id":"sample","connection_type":"sample","connectivity_testable":false,"name":"sample","permission_level_applies":true,"phase":"sample","resolved_permission_level":"sample","spec_observed":false}]',
        )
        call(
            client.airflow_connections.list_organization_airflow_connections,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections"
            ],
        )

    def test_create_organization_airflow_connection(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"airflow_name":"sample","collision":true,"conditions":[{"status":"sample","type_":"sample"}],"conn_id":"sample","connection_type":"sample","connectivity_testable":false,"name":"sample","permission_level_applies":true,"phase":"sample","resolved_permission_level":"sample","spec_observed":false}',
        )
        call(
            client.airflow_connections.create_organization_airflow_connection,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateAirflowConnectionRequest, '{"conn_id":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections"
            ],
        )

    def test_retrieve_organization_airflow_connection(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"airflow_name":"sample","collision":true,"conditions":[{"status":"sample","type_":"sample"}],"conn_id":"sample","connection_type":"sample","connectivity_testable":false,"name":"sample","permission_level_applies":true,"phase":"sample","resolved_permission_level":"sample","spec_observed":false}',
        )
        call(
            client.airflow_connections.retrieve_organization_airflow_connection,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "connection_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name"
            ],
        )

    def test_delete_organization_airflow_connection(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.airflow_connections.delete_organization_airflow_connection,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "connection_name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name"
            ],
        )

    def test_update_organization_airflow_connection(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.airflow_connections.update_organization_airflow_connection,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "connection_name",
            body=decode(PatchAirflowConnectionRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name"
            ],
        )

    def test_create_s3_session(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access_key_id":"sample","endpoint":"sample","region":"sample","secret_access_key":"sample","session_token":"sample"}',
        )
        call(
            client.airflow_connections.create_s3_session,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "connection_name",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name/s3-session"
            ],
        )
