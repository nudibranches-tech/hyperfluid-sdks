# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class ConsoleConfigTest(unittest.TestCase):
    def test_retrieve_config(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"app_version":"sample","bifrost_api_url":"sample","bifrost_sql_endpoint":"sample","ceph_zones":[{"id":"sample","name":"sample"}],"console_base_domain":"sample","console_public_url":"sample","console_service_account_client_id":"sample","feature_flags":["sapience_resources_enabled"],"llm_gateway_public_url":"sample","managed_mail":{"enabled":true},"oidc_base_url":"sample","oidc_expected_audiences":["sample"],"sapience_api_url":"sample"}',
        )
        call(client.console_config.retrieve_config)
        self.assertEqual(requests, ["GET /api/v1/config"])
