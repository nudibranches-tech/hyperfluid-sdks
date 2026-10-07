# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from hyperfluid.models import AcceptInvitationBody

from perseid_mock import call, decode, mock


class AcceptInvitationTest(unittest.TestCase):
    def test_accept_invitation(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.accept_invitation.accept_invitation,
            "token",
            body=decode(AcceptInvitationBody, "{}"),
        )
        self.assertEqual(requests, ["POST /api/v1/invitations/token/accept"])
