# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class GetSignupPageSettingsTest(unittest.TestCase):
    def test_list_signup_page_settings(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"background_intensity":-2147483648,"intended_use_mode":"optional","intended_use_options":[{"key":"sample","label":"sample"}],"partner_logo_urls":["sample"],"requester_kind_mode":"required","requester_kind_options":[{"asks_org_name":true,"key":"sample","label":"sample"}],"size_options":[{"description":"sample","key":"sample","title":"sample"}],"use_case_mode":"hidden"}',
        )
        call(client.get_signup_page_settings.list_signup_page_settings)
        self.assertEqual(requests, ["GET /api/v1/signup-page-settings"])
