# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import ExecuteFlinkSqlStatementRequest

from perseid_mock import call, decode, mock


class FlinkSqlSessionsTest(unittest.TestCase):
    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"session_id":"00000000-0000-0000-0000-000000000000"}',
        )
        call(
            client.flink_sql.sessions.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions"
            ],
        )

    def test_close(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.flink_sql.sessions.close,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_operation_results(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"columns":[{"data_type":"sample","name":"sample"}],"end_of_stream":true,"rows":[[{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}]],"truncated":false}',
        )
        call(
            client.flink_sql.sessions.list_operation_results,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/operations/3fa85f64-5717-4562-b3fc-2c963f66afa6/results"
            ],
        )

    def test_create_statement(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"operation_id":"00000000-0000-0000-0000-000000000000"}',
        )
        call(
            client.flink_sql.sessions.create_statement,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ExecuteFlinkSqlStatementRequest, '{"statement":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/statements"
            ],
        )
