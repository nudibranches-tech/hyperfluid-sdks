# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class PlacementGroupsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"choice_allowed":false,"items":[{"id":"sample","is_default":false,"machine_count":2147483647,"shared_pool":false,"zone_count":-123456789}],"spread":"Required"}',
        )
        call(client.placement_groups.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups"
            ],
        )
