# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import EdgeActionBody

from perseid_mock import call, decode, mock


class NetworkMapEdgesTest(unittest.TestCase):
    def test_cut(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"edge_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
        )
        call(
            client.network_map.edges.cut,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(EdgeActionBody, '{"reason":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map/edges/3fa85f64-5717-4562-b3fc-2c963f66afa6/cut"
            ],
        )

    def test_restore(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"edge_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
        )
        call(
            client.network_map.edges.restore,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(EdgeActionBody, '{"reason":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map/edges/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore"
            ],
        )

    def test_retrieve_traffic(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"available":false,"drop_reasons":[{"flows":-9007199254740993,"policy_denied":false,"reason":"sample"}],"drop_reasons_available":false,"dropped_per_sec":[{"at":"2023-12-31T23:59:59.999-05:30"}],"forwarded_per_sec":[{"at":"2023-12-31T23:59:59.999-05:30"}],"from":"2024-03-15T10:30:45.123+02:00","matched":false,"scope":"into_destination","step_secs":-9007199254740993,"to":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.network_map.edges.retrieve_traffic,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/network-map/edges/3fa85f64-5717-4562-b3fc-2c963f66afa6/traffic"
            ],
        )
