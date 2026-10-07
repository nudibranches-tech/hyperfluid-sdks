# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateIdentityProviderRequest,
    UpdateIdentityProviderRequest,
)

from perseid_mock import call, decode, mock


class IdentityProvidersTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"alias":"sample","client_id":"sample","display_name":"sample","enabled":true,"kind":"google"}]',
        )
        call(
            client.identity_providers.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"alias":"sample","client_id":"sample","display_name":"sample","enabled":true,"kind":"google"}',
        )
        call(
            client.identity_providers.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateIdentityProviderRequest,
                '{"alias":"sample","client_id":"sample","client_secret":"sample","display_name":"sample","kind":"github"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"alias":"sample","client_id":"sample","display_name":"sample","enabled":true,"kind":"google"}',
        )
        call(
            client.identity_providers.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "alias",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"alias":"sample","client_id":"sample","display_name":"sample","enabled":true,"kind":"google"}',
        )
        call(
            client.identity_providers.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "alias",
            body=decode(
                UpdateIdentityProviderRequest,
                '{"client_id":"sample","display_name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.identity_providers.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "alias",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias"
            ],
        )
