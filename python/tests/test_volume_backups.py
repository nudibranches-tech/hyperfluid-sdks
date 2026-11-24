# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateVolumeBackupRequest, CreateVolumeRestoreRequest

from perseid_mock import call, decode, mock


class VolumeBackupsTest(unittest.TestCase):
    def test_list_organization_harbor_volume_backup_coverage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"claim_name":"sample","consecutive_failures":-2147483648,"in_flight":false,"point_count":-2147483648,"source_kind":"ContainerApp","source_name":"sample","workspace":false}]',
        )
        call(
            client.volume_backups.list_organization_harbor_volume_backup_coverage,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backup-coverage"
            ],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"claim_name":"sample","in_flight":false,"name":"sample","origin":"Final","source_kind":"DevWorkstation","source_name":"sample","workspace":false}]',
        )
        call(
            client.volume_backups.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"claim_name":"sample","in_flight":false,"name":"sample","origin":"Final","source_kind":"DevWorkstation","source_name":"sample","workspace":false}',
        )
        call(
            client.volume_backups.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateVolumeBackupRequest, '{"claim_name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"claim_name":"sample","in_flight":false,"name":"sample","origin":"Final","source_kind":"DevWorkstation","source_name":"sample","workspace":false}',
        )
        call(
            client.volume_backups.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups/name"
            ],
        )

    def test_list_organization_harbor_volume_restores(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"backup_name":"sample","claim_name":"sample","consumer_kind":"ContainerApp","consumer_name":"sample","hold_retained":true,"in_flight":false,"mode":"InPlace","name":"sample","workspace":true}]',
        )
        call(
            client.volume_backups.list_organization_harbor_volume_restores,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores"
            ],
        )

    def test_create_organization_harbor_volume_restore(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"backup_name":"sample","claim_name":"sample","consumer_kind":"ContainerApp","consumer_name":"sample","hold_retained":true,"in_flight":false,"mode":"InPlace","name":"sample","workspace":true}',
        )
        call(
            client.volume_backups.create_organization_harbor_volume_restore,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateVolumeRestoreRequest,
                '{"backup_name":"sample","consumer_kind":"DevWorkstation","consumer_name":"sample","mode":"NewClaim"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores"
            ],
        )

    def test_retrieve_organization_harbor_volume_restore(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"backup_name":"sample","claim_name":"sample","consumer_kind":"ContainerApp","consumer_name":"sample","hold_retained":true,"in_flight":false,"mode":"InPlace","name":"sample","workspace":true}',
        )
        call(
            client.volume_backups.retrieve_organization_harbor_volume_restore,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores/name"
            ],
        )

    def test_delete_organization_harbor_volume_restore(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.volume_backups.delete_organization_harbor_volume_restore,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores/name"
            ],
        )
