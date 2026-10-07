# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class NewsletterTest(unittest.TestCase):
    def test_retrieve_unsubscribe(self) -> None:
        client, requests = mock(200, "text/plain", "sample")
        call(client.newsletter.retrieve_unsubscribe, "token")
        self.assertEqual(requests, ["GET /api/v1/newsletter/unsubscribe/token"])

    def test_update_unsubscribe(self) -> None:
        client, requests = mock(200, "text/plain", "sample")
        call(client.newsletter.update_unsubscribe, "token")
        self.assertEqual(requests, ["POST /api/v1/newsletter/unsubscribe/token"])
