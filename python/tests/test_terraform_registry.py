# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class TerraformRegistryTest(unittest.TestCase):
    def test_list_provider_versions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"versions":[{"platforms":[{"arch":"sample","os":"sample"}],"protocols":["sample"],"version":"sample"}]}',
        )
        call(
            client.terraform_registry.list_provider_versions,
            "namespace",
            "provider_type",
        )
        self.assertEqual(
            requests, ["GET /v1/providers/namespace/provider_type/versions"]
        )
