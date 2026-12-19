# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class GetInvitationAccessTest(unittest.TestCase):
    def test_retrieve_organization_invitation_access(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"assignments":[{"by_platform":false,"from_legacy":true,"role_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","role_name":"sample","scope":{"environments":[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","slug":"sample"}],"type":"organization"}}],"groups":[{"by_platform":false,"id":"00000000-0000-0000-0000-000000000000","name":"sample"}],"mode":"legacy"}',
        )
        call(
            client.get_invitation_access.retrieve_organization_invitation_access,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access"
            ],
        )
