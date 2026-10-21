# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class OrgStorageHarborsZonesTest(unittest.TestCase):
    def test_enable_storage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}',
        )
        call(
            client.org_storage.harbors.zones.enable_storage,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "harbor_slug",
            "zone_id",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug/zones/zone_id"
            ],
        )

    def test_disable_storage(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.org_storage.harbors.zones.disable_storage,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "harbor_slug",
            "zone_id",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors/harbor_slug/zones/zone_id"
            ],
        )
