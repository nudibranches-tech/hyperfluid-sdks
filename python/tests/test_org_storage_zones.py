# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class OrgStorageZonesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"driver":"cephRgw","enabled":false,"grant_primary":true,"granted":false,"name":"sample","primary":false,"ready":true,"s3_gateway_enabled":false,"zone_id":"sample"}]',
        )
        call(
            client.org_storage.zones.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones"
            ],
        )

    def test_enable(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_index_max_shards":-2147483648,"default_per_bucket_quota_gb":-2147483648,"freeze_writes":true,"name":"sample","namespace":"sample","ready":false,"replication_size":2147483647,"rgw_instances":-123456789,"storage_quota_gb":-2147483648}',
        )
        call(
            client.org_storage.zones.enable,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "zone_id",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/zones/zone_id"
            ],
        )
