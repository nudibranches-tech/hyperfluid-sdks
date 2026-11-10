# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateDataDockRequestBody, UpdateDataDockRequest

from perseid_mock import call, decode, mock


class DataDocksTest(unittest.TestCase):
    def test_create_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","host":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","port":123456789,"refresh_interval":-2147483648,"slug":"sample","status":"Deleting"}',
        )
        call(
            client.data_docks.create_crd,
            body=decode(
                CreateDataDockRequestBody,
                '{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","slug":"sample"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/data-docks/crd"])

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","host":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","port":123456789,"refresh_interval":-2147483648,"slug":"sample","status":"Deleting"}',
        )
        call(
            client.data_docks.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateDataDockRequest, "{}"),
        )
        self.assertEqual(
            requests, ["PATCH /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(client.data_docks.delete_crd, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["DELETE /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"],
        )

    def test_sleep(self) -> None:
        client, requests = mock(204, None, "")
        call(client.data_docks.sleep, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/sleep"],
        )

    def test_wake_up(self) -> None:
        client, requests = mock(204, None, "")
        call(client.data_docks.wake_up, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/wake-up"],
        )
