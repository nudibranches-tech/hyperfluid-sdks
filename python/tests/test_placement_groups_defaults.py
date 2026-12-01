# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetPlacementDefaultRequest

from perseid_mock import call, decode, mock


class PlacementGroupsDefaultsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"editable":false,"effective":true,"group":"sample","product":"VirtualMachine","shared_pool":true}]}',
        )
        call(
            client.placement_groups.defaults.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups/defaults"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.placement_groups.defaults.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SetPlacementDefaultRequest, '{"product":"ManagedPostgreSQL"}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/placement-groups/defaults"
            ],
        )
