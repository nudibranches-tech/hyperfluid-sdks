# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class NetworkMapTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"collector":{"lost_events":-9007199254740993,"refused_edges":9007199254740993,"state":"healthy","uncovered_secs":-9007199254740993},"edges":[{"cuttable":false,"destination":"sample","direction":"internal","first_seen":"2024-03-15T10:30:45.123+02:00","flow_count":9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_seen":"2024-03-15T10:30:45.123+02:00","protocol":"ICMP","source":"sample","verdict":"dropped"}],"nodes":[{"anonymous":false,"id":"sample","kind":"platform","label":"sample"}],"since":"2024-03-15T10:30:45.123+02:00","truncated":false}',
        )
        call(
            client.network_map.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map"
            ],
        )
