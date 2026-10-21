# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import DetachImageSourceRequest, SyncImageSourceRequest

from perseid_mock import call, decode, mock


class ContainerAppsGitSourceContainerAppsImageSourceTest(unittest.TestCase):
    def test_check(self) -> None:
        client, requests = mock(200, "application/json", '{"requested_at":"sample"}')
        call(
            client.container_apps_git_source.container_apps.image_source.check,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/check"
            ],
        )

    def test_detach(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.container_apps_git_source.container_apps.image_source.detach,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(DetachImageSourceRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/detach"
            ],
        )

    def test_sync(self) -> None:
        client, requests = mock(200, "application/json", '{"requested_at":"sample"}')
        call(
            client.container_apps_git_source.container_apps.image_source.sync,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SyncImageSourceRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/sync"
            ],
        )

    def test_list_syncs(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"attempts":-123456789,"first_seen_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"no_change","last_seen_at":"2023-12-31T23:59:59.999-05:30"}]}',
        )
        call(
            client.container_apps_git_source.container_apps.image_source.list_syncs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-source/syncs"
            ],
        )
