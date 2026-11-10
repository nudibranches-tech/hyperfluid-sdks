# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class CreateInvitationLinkTest(unittest.TestCase):
    def test_create_invitation_link(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"expires_at":"2023-12-31T23:59:59.999-05:30","invite_url":"sample"}',
        )
        call(
            client.create_invitation_link.create_invitation_link,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations/3fa85f64-5717-4562-b3fc-2c963f66afa6/link"
            ],
        )
