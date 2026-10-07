# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import VerifySignupRequestBody

from perseid_mock import call, decode, mock


class VerifySignupRequestTest(unittest.TestCase):
    def test_verify_signup_request(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.verify_signup_request.verify_signup_request,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(VerifySignupRequestBody, '{"code":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/signup-requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/verify"
            ],
        )
