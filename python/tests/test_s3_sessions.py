# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class S3SessionsTest(unittest.TestCase):
    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access_key_id":"sample","endpoint":"sample","internal_endpoint":"sample","region":"sample","secret_access_key":"sample","session_token":"sample","tenant":"sample"}',
        )
        call(client.s3_sessions.create, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-sessions"],
        )
