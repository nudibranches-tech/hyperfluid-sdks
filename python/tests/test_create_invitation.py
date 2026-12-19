# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateInvitationRequest

from perseid_mock import call, decode, mock


class CreateInvitationTest(unittest.TestCase):
    def test_create_organization_invitation(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","email":"alice@example.com","email_status":"pending","expires_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","status":"sample"}',
        )
        call(
            client.create_invitation.create_organization_invitation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateInvitationRequest, '{"email":"alice@example.com"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations"
            ],
        )
