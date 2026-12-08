# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import AttachVirtualMachineDiskRequestBody

from perseid_mock import call, decode, mock


class VirtualMachinesDisksTest(unittest.TestCase):
    def test_attach(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"cpu":"sample","created_at":"2023-12-31T23:59:59.999-05:30","disk":"sample","disks":[{"guest_path":"sample","serial":"sample","state":"PendingRestart","volume_name":"sample"}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","image_key":"sample","image_source_ref":"sample","memory":"sample","name":"sample","network":{"ports":[{"container_port":2147483647,"name":"sample"}],"service_state":"InvalidName"},"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","running":true,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.virtual_machines.disks.attach,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                AttachVirtualMachineDiskRequestBody,
                '{"serial":"sample","volume_name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/disks"
            ],
        )

    def test_detach(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"cpu":"sample","created_at":"2023-12-31T23:59:59.999-05:30","disk":"sample","disks":[{"guest_path":"sample","serial":"sample","state":"PendingRestart","volume_name":"sample"}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","image_key":"sample","image_source_ref":"sample","memory":"sample","name":"sample","network":{"ports":[{"container_port":2147483647,"name":"sample"}],"service_state":"InvalidName"},"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","running":true,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.virtual_machines.disks.detach,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "volume_name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/disks/volume_name"
            ],
        )
