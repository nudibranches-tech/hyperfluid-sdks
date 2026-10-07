# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class RegistryViewsTest(unittest.TestCase):
    def test_retrieve_organization_harbor_registry_catalog(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"repositories":[{"harbor":"sample","image":"sample","project":"sample","repository":"sample"}]}',
        )
        call(
            client.registry_views.retrieve_organization_harbor_registry_catalog,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/catalog"
            ],
        )

    def test_retrieve_organization_harbor_registry(self) -> None:
        client, requests = mock(
            200, "application/json", '{"schedule":"sample","suspended":true}'
        )
        call(
            client.registry_views.retrieve_organization_harbor_registry,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/gc"
            ],
        )

    def test_registry_organization_harbor(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.registry_views.registry_organization_harbor,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/gc"
            ],
        )

    def test_delete_organization_harbor_registry_project_image(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.registry_views.delete_organization_harbor_registry_project_image,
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

    def test_delete_organization_harbor_registry_project_image_manifest(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.registry_views.delete_organization_harbor_registry_project_image_manifest,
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

    def test_retrieve_organization_harbor_registry_project_image_scan(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"counts":{"critical":-123456789,"high":-2147483648,"low":2147483647,"medium":2147483647,"unknown":-2147483648},"created_at":"2024-03-15T10:30:45.123+02:00","digest":"sample","id":"00000000-0000-0000-0000-000000000000","registry_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","repository":"sample","status":"succeeded","trigger":"push","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.registry_views.retrieve_organization_harbor_registry_project_image_scan,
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

    def test_scan_organization_harbor_registry_project_image(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"counts":{"critical":-123456789,"high":-2147483648,"low":2147483647,"medium":2147483647,"unknown":-2147483648},"created_at":"2024-03-15T10:30:45.123+02:00","digest":"sample","id":"00000000-0000-0000-0000-000000000000","registry_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","repository":"sample","status":"succeeded","trigger":"push","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.registry_views.scan_organization_harbor_registry_project_image,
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

    def test_list_organization_harbor_registry_project_image_tags(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"repository":"sample","tags":[{"digest":"sample","size_bytes":9007199254740993,"tag":"sample"}]}',
        )
        call(
            client.registry_views.list_organization_harbor_registry_project_image_tags,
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

    def test_retrieve_organization_harbor_registry_usage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approximate_size_bytes":-9007199254740993,"byte_usage_pending":true,"projects":[{"approximate_size_bytes":9007199254740993,"project":"sample","repository_count":9007199254740993,"tag_count":-9007199254740993}],"repository_count":-9007199254740993,"tag_count":9007199254740993}',
        )
        call(
            client.registry_views.retrieve_organization_harbor_registry_usage,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/usage"
            ],
        )
