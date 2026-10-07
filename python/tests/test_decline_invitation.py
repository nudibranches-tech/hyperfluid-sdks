# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class DeclineInvitationTest(unittest.TestCase):
    def test_decline_invitation(self) -> None:
        client, requests = mock(204, None, "")
        call(client.decline_invitation.decline_invitation, "token")
        self.assertEqual(requests, ["POST /api/v1/invitations/token/decline"])
