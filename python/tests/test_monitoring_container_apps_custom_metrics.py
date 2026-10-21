# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CustomMetricsQueryRequest

from perseid_mock import call, decode, mock


class MonitoringContainerAppsCustomMetricsTest(unittest.TestCase):
    def test_list_names(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"names":["sample"],"range":"sample","resource_id":"sample"}',
        )
        call(
            client.monitoring.container_apps.custom_metrics.list_names,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/names"
            ],
        )

    def test_query(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"end":-9007199254740993,"range":"sample","resource_id":"sample","series":[{"label":"sample","labels":{"alpha":"sample"},"points":[{"ts":9007199254740993}]}],"start":-9007199254740993,"step_seconds":9007199254740993,"truncated":false}',
        )
        call(
            client.monitoring.container_apps.custom_metrics.query,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CustomMetricsQueryRequest, '{"query":"sample","range":"6h"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/monitoring/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/custom-metrics/query"
            ],
        )
