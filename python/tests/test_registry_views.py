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

    def test_retrieve_organization_harbor_registry_usage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"approximate_size_bytes":-9007199254740993,"byte_usage_pending":true,"projects":[{"approximate_size_bytes":-9007199254740993,"project":"sample","repository_count":9007199254740993,"tag_count":9007199254740993}],"repository_count":-9007199254740993,"tag_count":-9007199254740993}',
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
