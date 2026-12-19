# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class GetInvitationPreviewTest(unittest.TestCase):
    def test_preview_invitation(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"email":"alice@example.com","expires_at":"2023-12-31T23:59:59.999-05:30","inviter_name":"sample","is_accepted":false,"is_declined":true,"is_expired":false,"organization_name":"sample","organization_slug":"sample"}',
        )
        call(client.get_invitation_preview.preview_invitation, "token")
        self.assertEqual(requests, ["GET /api/v1/invitations/token/preview"])
