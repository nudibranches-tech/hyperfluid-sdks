# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class GetSignupPageCopyTest(unittest.TestCase):
    def test_retrieve_signup_page_copy(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bundles":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"locale":"sample"}',
        )
        call(client.get_signup_page_copy.retrieve_signup_page_copy, "locale")
        self.assertEqual(requests, ["GET /api/v1/signup-page-copy/locale"])
