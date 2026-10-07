# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class BifrostTest(unittest.TestCase):
    def test_list_features(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"full_text_search_enabled":false,"graphql_enabled":true,"mcp_enabled":false,"openapi_enabled":true,"postgresql_enabled":false,"vector_search_enabled":true}',
        )
        call(client.bifrost.list_features)
        self.assertEqual(requests, ["GET /api/v1/bifrost/features"])

    def test_retrieve_info(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"graphql_url_template":"sample","pgwire_endpoint":"sample","rest_url":"sample"}',
        )
        call(client.bifrost.retrieve_info)
        self.assertEqual(requests, ["GET /api/v1/bifrost/info"])
