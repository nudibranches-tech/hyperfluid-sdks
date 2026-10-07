# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from hyperfluid.models import RegisterInvitationRequest

from perseid_mock import call, decode, mock


class RegisterInvitationTest(unittest.TestCase):
    def test_register_invitation(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.register_invitation.register_invitation,
            "token",
            body=decode(
                RegisterInvitationRequest,
                '{"first_name":"sample","last_name":"sample","password":"sample"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/invitations/token/register"])
