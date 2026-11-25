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
