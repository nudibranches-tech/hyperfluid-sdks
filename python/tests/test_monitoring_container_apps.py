# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class MonitoringContainerAppsTest(unittest.TestCase):
    def test_list_logs(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"30m","resource_id":"sample","resource_type":"sample","sources":[{"hits":-9007199254740993}],"start":9007199254740993,"truncated":false}',
        )
        call(
            client.monitoring.container_apps.list_logs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"
            ],
        )

    def test_list_metrics(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"end":-9007199254740993,"panels":[{"id":"sample","kind":"stat","series":[{"label":"sample","points":[{"ts":-9007199254740993}]}],"title":"sample","unit":"ops_per_second"}],"range":"sample","resource_id":"sample","resource_type":"sample","start":9007199254740993,"step_seconds":-9007199254740993}',
        )
        call(
            client.monitoring.container_apps.list_metrics,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"
            ],
        )

    def test_list_volumes(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"resource_id":"sample","volumes":[{"claim_name":"sample","mount_path":"sample","name":"sample","size":"sample"}]}',
        )
        call(
            client.monitoring.container_apps.list_volumes,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/volumes"
            ],
        )
