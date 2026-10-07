# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class RegistryTest(unittest.TestCase):
    def test_retrieve_token(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access_token":"sample","expires_in":9007199254740993,"issued_at":"sample","token":"sample"}',
        )
        call(client.registry.retrieve_token)
        self.assertEqual(requests, ["GET /registry/token"])
