# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import PatchOrgStorageRequest, PatchHarborStorageBindingRequest

from perseid_mock import call, decode, mock


class OrgStorageTest(unittest.TestCase):
    def test_retrieve_organization_storage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":2147483647,"storage_quota_gb":-2147483648}',
        )
        call(
            client.org_storage.retrieve_organization_storage,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage"],
        )

    def test_update_organization_storage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":2147483647,"storage_quota_gb":-2147483648}',
        )
        call(
            client.org_storage.update_organization_storage,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PatchOrgStorageRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage"
            ],
        )

    def test_list_organization_storage_harbors(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}]',
        )
        call(
            client.org_storage.list_organization_storage_harbors,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors"
            ],
        )

    def test_update_organization_storage_harbor(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}',
        )
        call(
            client.org_storage.update_organization_storage_harbor,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "harbor_slug",
            body=decode(PatchHarborStorageBindingRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug"
            ],
        )

    def test_list_organization_storage_zones(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"enabled":true,"name":"sample","primary":false,"ready":true,"s3_gateway_enabled":false,"zone_id":"sample"}]',
        )
        call(
            client.org_storage.list_organization_storage_zones,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones"
            ],
        )

    def test_enable_zone(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":2147483647,"storage_quota_gb":-2147483648}',
        )
        call(
            client.org_storage.enable_zone,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "zone_id",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones/zone_id"
            ],
        )
