# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class DevWorkstationsEgressFlowsTest(unittest.TestCase):
    def test_list_dev_workstation_egress_flows(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"flows":[{"count":-9007199254740993,"destination":"sample","kind":"identity","last_seen":"2024-03-15T10:30:45.123+02:00","verdict":"forwarded"}],"window_secs":9007199254740993}',
        )
        call(
            client.dev_workstations_egress_flows.list_dev_workstation_egress_flows,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/flows"
            ],
        )
