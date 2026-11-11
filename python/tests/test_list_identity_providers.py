# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class ListIdentityProvidersTest(unittest.TestCase):
    def test_list_invitation_identity_providers(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"alias":"sample","display_name":"sample","enforced":false}]',
        )
        call(client.list_identity_providers.list_invitation_identity_providers, "token")
        self.assertEqual(requests, ["GET /api/v1/invitations/token/identity-providers"])
