# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    SetServiceAccountAttributesRequest,
    AddServiceAccountAttributeRequest,
)

from perseid_mock import call, decode, mock


class ServiceAccountsAttributesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(200, "application/json", '{"attributes":["sample"]}')
        call(
            client.service_accounts.attributes.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.service_accounts.attributes.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                SetServiceAccountAttributesRequest, '{"attributes":["sample"]}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.service_accounts.attributes.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AddServiceAccountAttributeRequest, '{"attribute":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.service_accounts.attributes.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "attribute",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes/attribute"
            ],
        )
