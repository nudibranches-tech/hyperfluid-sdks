# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class PipelinesStatsApiTest(unittest.TestCase):
    def test_get_pipelines_stats(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"active":-9007199254740993,"by_type":[{"count":-9007199254740993,"type":"sample"}],"recent":[{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","org_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":false,"suspended":false,"type":"sample"}],"suspended":9007199254740993,"total":-9007199254740993}',
        )
        call(
            client.pipelines.stats.get_pipelines_stats,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/stats"
            ],
        )

    def test_get_pipeline_stats(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"completed_runs":-9007199254740993,"failed_runs":9007199254740993,"total_failures":9007199254740993,"total_runs":-9007199254740993}',
        )
        call(
            client.pipelines.stats.get_pipeline_stats,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/stats"
            ],
        )
