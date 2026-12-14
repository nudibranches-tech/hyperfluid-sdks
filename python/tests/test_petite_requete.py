# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    SqlCopilotRequest,
    ExecuteRequest,
    CreateSavedQueryRequest,
    UpdateSavedQueryRequest,
)

from perseid_mock import call, decode, mock


class PetiteRequeteTest(unittest.TestCase):
    def test_list_harbor_tiny_query_analytics_slow_queries(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2024-03-15T10:30:45.123+02:00","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","status":"sample","user_id":"00000000-0000-0000-0000-000000000000"}]',
        )
        call(
            client.petite_requete.list_harbor_tiny_query_analytics_slow_queries,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/slow-queries"
            ],
        )

    def test_retrieve_harbor_tiny_query_analytics_summary(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"failed_queries":-9007199254740993,"success_rate":-0.000123456789,"successful_queries":9007199254740993,"total_queries":9007199254740993}',
        )
        call(
            client.petite_requete.retrieve_harbor_tiny_query_analytics_summary,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/summary"
            ],
        )

    def test_list_harbor_tiny_query_analytics_trends(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"granularity":"sample","points":[{"bucket":"2023-12-31T23:59:59.999-05:30","failed_count":-9007199254740993,"query_count":9007199254740993}]}',
        )
        call(
            client.petite_requete.list_harbor_tiny_query_analytics_trends,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/trends"
            ],
        )

    def test_list_harbor_tiny_query_history(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"created_at":"2024-03-15T10:30:45.123+02:00","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","sql_text":"sample","status":"sample","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.petite_requete.list_harbor_tiny_query_history,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/history"
            ],
        )

    def test_list_harbor_tiny_query_limits(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"default_timeout_seconds":-9007199254740993,"max_timeout_seconds":9007199254740993,"min_timeout_seconds":-9007199254740993}',
        )
        call(
            client.petite_requete.list_harbor_tiny_query_limits,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/limits"
            ],
        )

    def test_list_harbor_tiny_query_queries(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","tags":["sample"],"title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","visibility":"sample"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.petite_requete.list_harbor_tiny_query_queries,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/queries"
            ],
        )

    def test_list_harbor_tiny_query_queries_tags(self) -> None:
        client, requests = mock(200, "application/json", '{"tags":["sample"]}')
        call(
            client.petite_requete.list_harbor_tiny_query_queries_tags,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/queries/tags"
            ],
        )

    def test_tiny_query_copilot_generate(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"model":"sample","sql":"sample","statement_type":"sample"}',
        )
        call(
            client.petite_requete.tiny_query_copilot_generate,
            body=decode(
                SqlCopilotRequest,
                '{"data_dock_id":"00000000-0000-0000-0000-000000000000"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/tiny-query/copilot/generate"])

    def test_tiny_query_execute(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"columns":[{"data_type":"sample","name":"sample"}],"execution_time_ms":9007199254740993,"has_more":false,"query_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rows":[[{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}]],"total_rows":9007199254740993}',
        )
        call(
            client.petite_requete.tiny_query_execute,
            body=decode(
                ExecuteRequest,
                '{"data_dock_id":"00000000-0000-0000-0000-000000000000","sql":"sample"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/tiny-query/execute"])

    def test_retrieve_tiny_query_history(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","status":"sample","user_id":"00000000-0000-0000-0000-000000000000"}',
        )
        call(
            client.petite_requete.retrieve_tiny_query_history,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/tiny-query/history/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_cancel_tiny_query_history(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.petite_requete.cancel_tiny_query_history,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/tiny-query/history/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel"
            ],
        )

    def test_create_tiny_query_query(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","tags":["sample"],"title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","visibility":"sample"}',
        )
        call(
            client.petite_requete.create_tiny_query_query,
            body=decode(
                CreateSavedQueryRequest,
                '{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","title":"sample"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/tiny-query/queries"])

    def test_retrieve_tiny_query_query(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","tags":["sample"],"title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","visibility":"sample"}',
        )
        call(
            client.petite_requete.retrieve_tiny_query_query,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_update_tiny_query_query(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","tags":["sample"],"title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","visibility":"sample"}',
        )
        call(
            client.petite_requete.update_tiny_query_query,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateSavedQueryRequest, "{}"),
        )
        self.assertEqual(
            requests,
            ["PUT /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_delete_tiny_query_query(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.petite_requete.delete_tiny_query_query,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["DELETE /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_run_tiny_query_query(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"columns":[{"data_type":"sample","name":"sample"}],"execution_time_ms":9007199254740993,"has_more":false,"query_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rows":[[{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}]],"total_rows":9007199254740993}',
        )
        call(
            client.petite_requete.run_tiny_query_query,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6/run"
            ],
        )

    def test_retrieve_tiny_query_result(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"has_more":false,"rows":[[{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}]],"total_rows":-9007199254740993}',
        )
        call(
            client.petite_requete.retrieve_tiny_query_result,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/tiny-query/results/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_create_tiny_query_run(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"query_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"completed"}',
        )
        call(
            client.petite_requete.create_tiny_query_run,
            body=decode(
                ExecuteRequest,
                '{"data_dock_id":"00000000-0000-0000-0000-000000000000","sql":"sample"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/tiny-query/runs"])

    def test_retrieve_tiny_query_run(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"query_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"completed"}',
        )
        call(
            client.petite_requete.retrieve_tiny_query_run,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/tiny-query/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_retrieve_tiny_query_schema(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"catalogs":[{"catalog_name":"sample","schemas":[{"schema_name":"sample","tables":[{"catalog_name":"sample","columns":[{"data_type":"Timestamp","name":"sample"}],"schema_name":"sample","table_name":"sample"}]}]}]}',
        )
        call(
            client.petite_requete.retrieve_tiny_query_schema,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/tiny-query/schema/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )
