# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class RegistryViewsProjectsImagesTest(unittest.TestCase):
    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.registry_views.projects.images.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "image",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image"
            ],
        )

    def test_delete_manifest(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.registry_views.projects.images.delete_manifest,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "image",
            "digest",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/manifests/digest"
            ],
        )

    def test_retrieve_scan(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"counts":{"critical":-123456789,"high":-2147483648,"low":2147483647,"medium":2147483647,"unknown":-2147483648},"created_at":"2024-03-15T10:30:45.123+02:00","digest":"sample","id":"00000000-0000-0000-0000-000000000000","registry_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","repository":"sample","status":"succeeded","trigger":"push","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.registry_views.projects.images.retrieve_scan,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "image",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/scan"
            ],
        )

    def test_scan(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"counts":{"critical":-123456789,"high":-2147483648,"low":2147483647,"medium":2147483647,"unknown":-2147483648},"created_at":"2024-03-15T10:30:45.123+02:00","digest":"sample","id":"00000000-0000-0000-0000-000000000000","registry_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","repository":"sample","status":"succeeded","trigger":"push","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.registry_views.projects.images.scan,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "image",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/scan"
            ],
        )

    def test_list_tags(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"repository":"sample","tags":[{"digest":"sample","size_bytes":9007199254740993,"tag":"sample"}]}',
        )
        call(
            client.registry_views.projects.images.list_tags,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "image",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6/images/image/tags"
            ],
        )
