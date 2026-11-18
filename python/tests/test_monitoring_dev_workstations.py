# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class MonitoringDevWorkstationsTest(unittest.TestCase):
    def test_list_logs(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"30m","resource_id":"sample","resource_type":"sample","sources":[{"hits":-9007199254740993}],"start":9007199254740993,"truncated":false}',
        )
        call(
            client.monitoring.dev_workstations.list_logs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"
            ],
        )

    def test_list_metrics(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
        )
        call(
            client.monitoring.dev_workstations.list_metrics,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"
            ],
        )

    def test_retrieve_setup_report(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"outcome":"succeeded","output_truncated":false,"script_output":["sample"]}',
        )
        call(
            client.monitoring.dev_workstations.retrieve_setup_report,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/dev-workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/setup-report"
            ],
        )
