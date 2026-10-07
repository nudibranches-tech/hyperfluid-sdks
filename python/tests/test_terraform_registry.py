# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class TerraformRegistryTest(unittest.TestCase):
    def test_retrieve_terraform(self) -> None:
        client, requests = mock(200, "application/json", '{"providers.v1":"sample"}')
        call(client.terraform_registry.retrieve_terraform)
        self.assertEqual(requests, ["GET /.well-known/terraform.json"])

    def test_download_artifact(self) -> None:
        client, requests = mock(204, None, "")
        call(client.terraform_registry.download_artifact, "version", "filename")
        self.assertEqual(
            requests, ["GET /downloads/terraform-provider/version/filename"]
        )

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

    def test_download(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"arch":"sample","download_url":"sample","filename":"sample","os":"sample","protocols":["sample"],"shasum":"sample","shasums_signature_url":"sample","shasums_url":"sample","signing_keys":{"gpg_public_keys":[{"ascii_armor":"sample","key_id":"sample"}]}}',
        )
        call(
            client.terraform_registry.download,
            "namespace",
            "provider_type",
            "version",
            "os",
            "arch",
        )
        self.assertEqual(
            requests,
            ["GET /v1/providers/namespace/provider_type/version/download/os/arch"],
        )
