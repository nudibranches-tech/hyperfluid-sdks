# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class CliTest(unittest.TestCase):
    def test_retrieve_version(self) -> None:
        client, requests = mock(200, "application/json", '{"version":"sample"}')
        call(client.cli.retrieve_version)
        self.assertEqual(requests, ["GET /api/v1/cli/version"])
