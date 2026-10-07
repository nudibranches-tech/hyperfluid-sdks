# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class PostgresqlGetPostgresqlDataContainerTest(unittest.TestCase):
    def test_retrieve_data_container_postgresql(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data_dock_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","secret_name":"sample"}',
        )
        call(
            client.postgresql_get_postgresql_data_container.retrieve_data_container_postgresql,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-containers/postgresql/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
