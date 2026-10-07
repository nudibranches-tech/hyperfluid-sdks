# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetUserAttributesRequest, AddUserAttributeRequest

from perseid_mock import call, decode, mock


class UserAttributesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"users":[{"attributes":["sample"],"user_id":"00000000-0000-0000-0000-000000000000"}]}',
        )
        call(client.user_attributes.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/user-attributes"
            ],
        )

    def test_list_organization_user_attributes(self) -> None:
        client, requests = mock(200, "application/json", '{"attributes":["sample"]}')
        call(
            client.user_attributes.list_organization_user_attributes,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"
            ],
        )

    def test_update_organization_user_attributes(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.user_attributes.update_organization_user_attributes,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SetUserAttributesRequest, '{"attributes":["sample"]}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"
            ],
        )

    def test_create_organization_user_attribute(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.user_attributes.create_organization_user_attribute,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AddUserAttributeRequest, '{"attribute":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"
            ],
        )

    def test_delete_organization_user_attribute(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.user_attributes.delete_organization_user_attribute,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "attribute",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes/attribute"
            ],
        )
