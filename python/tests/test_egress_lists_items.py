# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import AddEgressItemRequest

from perseid_mock import call, decode, mock


class EgressListsItemsTest(unittest.TestCase):
    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"destination":"sample","held_by_environment":true,"held_by_organization":false,"key":"sample","list":"sample","offered_by_platform":true,"rule":{},"status":"refused"}',
        )
        call(
            client.egress.lists.items.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
            body=decode(AddEgressItemRequest, '{"rule":{}}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name/items"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.egress.lists.items.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
            "item_key",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name/items/item_key"
            ],
        )
