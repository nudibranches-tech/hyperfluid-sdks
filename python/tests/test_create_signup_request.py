# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from hyperfluid.models import CreateSignupRequestBody

from perseid_mock import call, decode, mock


class CreateSignupRequestTest(unittest.TestCase):
    def test_create_signup_request(self) -> None:
        client, requests = mock(
            200, "application/json", '{"id":"00000000-0000-0000-0000-000000000000"}'
        )
        call(
            client.create_signup_request.create_signup_request,
            body=decode(
                CreateSignupRequestBody,
                '{"email":"alice@example.com","intended_use":"production","requested_size":"s","requester_kind":"company","use_case":"sample"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/signup-requests"])
