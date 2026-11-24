# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    PatchBackupTargetCrdRequestBody,
    CreateBackupTargetCrdRequestBody,
)

from perseid_mock import call, decode, mock


class BackupTargetsTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","destination_path":"sample","endpoint_url":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","insecure":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","retention_days":-2147483648,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.backup_targets.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access_key_secret_name":"sample","destination_path":"sample","endpoint_url":"sample","retention_days":123456789,"secret_access_key_secret_name":"sample"}',
        )
        call(
            client.backup_targets.retrieve_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.backup_targets.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_update_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.backup_targets.update_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PatchBackupTargetCrdRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_list_volume_points(self) -> None:
        client, requests = mock(
            200, "application/json", '{"restorable_points":-2147483648}'
        )
        call(
            client.backup_targets.list_volume_points,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-points"
            ],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","destination_path":"sample","endpoint_url":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","insecure":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","retention_days":-2147483648,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}]',
        )
        call(
            client.backup_targets.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets"
            ],
        )

    def test_create_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","destination_path":"sample","endpoint_url":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","insecure":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","retention_days":-2147483648,"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.backup_targets.create_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateBackupTargetCrdRequestBody,
                '{"name":"sample","source":{"mode":"internal","bucket_name":"sample"}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/backup-targets/crd"
            ],
        )
