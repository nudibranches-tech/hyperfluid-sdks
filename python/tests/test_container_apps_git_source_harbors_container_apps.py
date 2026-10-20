# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    LinkForgejoCredentialRequest,
    PreviewImageSourceRequest,
    TestGitCredentialRequest,
)

from perseid_mock import call, decode, mock


class ContainerAppsGitSourceHarborsContainerAppsTest(unittest.TestCase):
    def test_image_source_forgejo_credential(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"credential":"sample","replaced":true,"username":"sample"}',
        )
        call(
            client.container_apps_git_source.harbors.container_apps.image_source_forgejo_credential,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(LinkForgejoCredentialRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/forgejo-credential"
            ],
        )

    def test_preview_image_source(self) -> None:
        client, requests = mock(
            200, "application/json", '{"containers":["sample"],"ok":true}'
        )
        call(
            client.container_apps_git_source.harbors.container_apps.preview_image_source,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                PreviewImageSourceRequest,
                '{"source":{"credential":{"name":"sample","type":"controlplane"},"provider":"github","repository":"sample"}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/preview"
            ],
        )

    def test_test_git_credential(self) -> None:
        client, requests = mock(200, "application/json", '{"ok":true,"truncated":true}')
        call(
            client.container_apps_git_source.harbors.container_apps.test_git_credential,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                TestGitCredentialRequest, '{"credential":"sample","provider":"gitlab"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/test-credential"
            ],
        )
