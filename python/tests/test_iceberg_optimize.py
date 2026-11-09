# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import UpsertOptimizeConfigRequest

from perseid_mock import call, decode, mock


class IcebergOptimizeTest(unittest.TestCase):
    def test_retrieve_data_container_optimize(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"analyze_statistics_enabled":false,"compact_files_enabled":true,"created_at":"2024-03-15T10:30:45.123+02:00","data_container_id":"00000000-0000-0000-0000-000000000000","exclude_patterns":["sample"],"expire_snapshots_enabled":false,"id":"00000000-0000-0000-0000-000000000000","include_patterns":["sample"],"max_parallel_tables":-2147483648,"remove_orphan_files_enabled":false,"schedule":"sample","skip_unchanged":false,"suspend":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.iceberg_optimize.retrieve_data_container_optimize,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize"
            ],
        )

    def test_update_data_container_optimize(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"analyze_statistics_enabled":false,"compact_files_enabled":true,"created_at":"2024-03-15T10:30:45.123+02:00","data_container_id":"00000000-0000-0000-0000-000000000000","exclude_patterns":["sample"],"expire_snapshots_enabled":false,"id":"00000000-0000-0000-0000-000000000000","include_patterns":["sample"],"max_parallel_tables":-2147483648,"remove_orphan_files_enabled":false,"schedule":"sample","skip_unchanged":false,"suspend":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.iceberg_optimize.update_data_container_optimize,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpsertOptimizeConfigRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize"
            ],
        )

    def test_delete_data_container_optimize(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.iceberg_optimize.delete_data_container_optimize,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize"
            ],
        )

    def test_list_data_container_optimize_history(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","optimize_config_id":"00000000-0000-0000-0000-000000000000","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","trigger_source":"sample"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.iceberg_optimize.list_data_container_optimize_history,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/history"
            ],
        )

    def test_retrieve_data_container_optimize_summary(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bytes_reclaimed":9007199254740993,"files_removed":-9007199254740993,"runs_failed":-9007199254740993,"runs_running":9007199254740993,"runs_succeeded":-9007199254740993,"runs_total":9007199254740993,"snapshots_expired":-9007199254740993,"window_days":-2147483648}',
        )
        call(
            client.iceberg_optimize.retrieve_data_container_optimize_summary,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/summary"
            ],
        )

    def test_optimize_trigger_data_container(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","optimize_config_id":"00000000-0000-0000-0000-000000000000","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","trigger_source":"sample"}',
        )
        call(
            client.iceberg_optimize.optimize_trigger_data_container,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/optimize/trigger"
            ],
        )
