# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateVirtualMachineCrdRequestBody,
    PatchVirtualMachineCrdRequestBody,
    ReleaseRootDiskRequestBody,
)

from perseid_mock import call, decode, mock


class VirtualMachinesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"cpu":"sample","created_at":"2024-03-15T10:30:45.123+02:00","disk":"sample","disks":[{"guest_path":"sample","serial":"sample","state":"PendingStart","volume_name":"sample"}],"harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","image_key":"sample","image_source_ref":"sample","memory":"sample","name":"sample","network":{"ports":[{"container_port":-123456789,"name":"sample"}],"service_state":"ApplyFailed"},"organization_id":"00000000-0000-0000-0000-000000000000","running":true,"slug":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.virtual_machines.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines"
            ],
        )

    def test_create_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"cpu":"sample","created_at":"2023-12-31T23:59:59.999-05:30","disk":"sample","disks":[{"guest_path":"sample","serial":"sample","state":"PendingRestart","volume_name":"sample"}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","image_key":"sample","image_source_ref":"sample","memory":"sample","name":"sample","network":{"ports":[{"container_port":2147483647,"name":"sample"}],"service_state":"InvalidName"},"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","running":true,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.virtual_machines.create_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateVirtualMachineCrdRequestBody,
                '{"cpu":"sample","disk":"sample","image_key":"sample","image_source_ref":"sample","memory":"sample","name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/crd"
            ],
        )

    def test_retrieve_image_catalog(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"sources":[{"images":[{"description":"sample","key":"sample"}],"name":"sample"}]}',
        )
        call(
            client.virtual_machines.retrieve_image_catalog,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/image-catalog"
            ],
        )

    def test_list_tags(self) -> None:
        client, requests = mock(200, "application/json", '{"tags":["sample"]}')
        call(
            client.virtual_machines.list_tags,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/tags"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"cpu":"sample","created_at":"2023-12-31T23:59:59.999-05:30","disk":"sample","disks":[{"guest_path":"sample","serial":"sample","state":"PendingRestart","volume_name":"sample"}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","image_key":"sample","image_source_ref":"sample","memory":"sample","name":"sample","network":{"ports":[{"container_port":2147483647,"name":"sample"}],"service_state":"InvalidName"},"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","running":true,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.virtual_machines.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.virtual_machines.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_update_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.virtual_machines.update_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PatchVirtualMachineCrdRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_retrieve_media_catalog(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"sources":[{"images":[{"description":"sample","key":"sample"}],"name":"sample"}]}',
        )
        call(
            client.virtual_machines.retrieve_media_catalog,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/media-catalog"
            ],
        )

    def test_delete_pending_changes(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.virtual_machines.delete_pending_changes,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/pending-changes"
            ],
        )

    def test_restart(self) -> None:
        client, requests = mock(200, "application/json", '{"restart_request":"sample"}')
        call(
            client.virtual_machines.restart,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/restart"
            ],
        )

    def test_root_disk_release(self) -> None:
        client, requests = mock(200, "application/json", '{"volume_name":"sample"}')
        call(
            client.virtual_machines.root_disk_release,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ReleaseRootDiskRequestBody, '{"volume_name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/root-disk/release"
            ],
        )
