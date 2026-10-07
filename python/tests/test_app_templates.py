# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class AppTemplatesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","singleton":false,"spec":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}]',
        )
        call(client.app_templates.list)
        self.assertEqual(requests, ["GET /api/v1/app-templates"])

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","singleton":false,"spec":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}',
        )
        call(client.app_templates.retrieve, "name", "version")
        self.assertEqual(requests, ["GET /api/v1/app-templates/name/version"])

    def test_retrieve_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(client.app_templates.retrieve_crd, "name", "version")
        self.assertEqual(requests, ["GET /api/v1/app-templates/name/version/crd"])
