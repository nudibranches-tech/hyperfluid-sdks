# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import UpdateDataDockResourceGroupsRequestBody

from perseid_mock import call, decode, mock


class SuperResourceGroupsHandlersTest(unittest.TestCase):
    def test_list_data_dock_resource_groups(self) -> None:
        client, requests = mock(200, "application/json", '{"catch_all_group":"sample"}')
        call(
            client.super_resource_groups_handlers.list_data_dock_resource_groups,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-groups"
            ],
        )

    def test_update_data_dock_resource_groups(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.super_resource_groups_handlers.update_data_dock_resource_groups,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateDataDockResourceGroupsRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-groups"
            ],
        )
