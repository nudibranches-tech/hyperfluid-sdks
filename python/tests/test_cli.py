# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class CliTest(unittest.TestCase):
    def test_retrieve_version(self) -> None:
        client, requests = mock(200, "application/json", '{"version":"sample"}')
        call(client.cli.retrieve_version)
        self.assertEqual(requests, ["GET /api/v1/cli/version"])

    def test_download_darwin_aarch64(self) -> None:
        client, requests = mock(200, "application/octet-stream", "sample")
        call(client.cli.download_darwin_aarch64)
        self.assertEqual(requests, ["GET /downloads/hfctl-darwin-aarch64"])

    def test_download_darwin_aarch64_sha256(self) -> None:
        client, requests = mock(200, "text/plain", "sample")
        call(client.cli.download_darwin_aarch64_sha256)
        self.assertEqual(requests, ["GET /downloads/hfctl-darwin-aarch64.sha256"])

    def test_download_darwin_x86(self) -> None:
        client, requests = mock(200, "application/octet-stream", "sample")
        call(client.cli.download_darwin_x86)
        self.assertEqual(requests, ["GET /downloads/hfctl-darwin-x86_64"])

    def test_download_darwin_x86_sha256(self) -> None:
        client, requests = mock(200, "text/plain", "sample")
        call(client.cli.download_darwin_x86_sha256)
        self.assertEqual(requests, ["GET /downloads/hfctl-darwin-x86_64.sha256"])

    def test_download_aarch64(self) -> None:
        client, requests = mock(200, "application/octet-stream", "sample")
        call(client.cli.download_aarch64)
        self.assertEqual(requests, ["GET /downloads/hfctl-linux-aarch64"])

    def test_download_aarch64_sha256(self) -> None:
        client, requests = mock(200, "text/plain", "sample")
        call(client.cli.download_aarch64_sha256)
        self.assertEqual(requests, ["GET /downloads/hfctl-linux-aarch64.sha256"])

    def test_download_x86(self) -> None:
        client, requests = mock(200, "application/octet-stream", "sample")
        call(client.cli.download_x86)
        self.assertEqual(requests, ["GET /downloads/hfctl-linux-x86_64"])

    def test_download_x86_sha256(self) -> None:
        client, requests = mock(200, "text/plain", "sample")
        call(client.cli.download_x86_sha256)
        self.assertEqual(requests, ["GET /downloads/hfctl-linux-x86_64.sha256"])

    def test_download_windows_x86(self) -> None:
        client, requests = mock(200, "application/octet-stream", "sample")
        call(client.cli.download_windows_x86)
        self.assertEqual(requests, ["GET /downloads/hfctl-windows-x86_64.exe"])

    def test_download_windows_x86_sha256(self) -> None:
        client, requests = mock(200, "text/plain", "sample")
        call(client.cli.download_windows_x86_sha256)
        self.assertEqual(requests, ["GET /downloads/hfctl-windows-x86_64.exe.sha256"])

    def test_download_install_ps1(self) -> None:
        client, requests = mock(200, "text/plain", "sample")
        call(client.cli.download_install_ps1)
        self.assertEqual(requests, ["GET /downloads/install.ps1"])

    def test_download_install_sh(self) -> None:
        client, requests = mock(200, "text/plain", "sample")
        call(client.cli.download_install_sh)
        self.assertEqual(requests, ["GET /downloads/install.sh"])
