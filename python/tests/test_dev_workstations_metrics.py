# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class DevWorkstationsMetricsTest(unittest.TestCase):
    def test_list_dev_workstation_metrics(self) -> None:
        client, requests = mock(200, "application/json", "{}")
        call(
            client.dev_workstations_metrics.list_dev_workstation_metrics,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/metrics"],
        )
