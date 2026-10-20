# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import PatchHarborStorageBindingRequest

from perseid_mock import call, decode, mock


class OrgStorageHarborsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}]',
        )
        call(
            client.org_storage.harbors.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage/harbors"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"harbor_slug":"sample","name":"sample","namespace":"sample","owner_user_ensured":true,"quota_gb":-2147483648,"ready":true,"tenant":"sample","tenant_ensured":false,"zone_id":"sample"}',
        )
        call(
            client.org_storage.harbors.update,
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
