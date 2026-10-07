# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class GetInvitationPreviewTest(unittest.TestCase):
    def test_preview_invitation(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"email":"alice@example.com","expires_at":"2024-03-15T10:30:45.123+02:00","inviter_name":"sample","is_accepted":true,"is_declined":false,"is_expired":true,"organization_name":"sample","organization_slug":"sample"}',
        )
        call(client.get_invitation_preview.preview_invitation, "token")
        self.assertEqual(requests, ["GET /api/v1/invitations/token/preview"])
