# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateRegistryProjectRequestBody

from perseid_mock import call, decode, mock


class RegistryProjectsTest(unittest.TestCase):
    def test_list_organization_harbor_registry_projects(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","registry_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}]',
        )
        call(
            client.registry_projects.list_organization_harbor_registry_projects,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects"
            ],
        )

    def test_create_organization_harbor_registry_project(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","registry_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.registry_projects.create_organization_harbor_registry_project,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateRegistryProjectRequestBody, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects"
            ],
        )

    def test_retrieve_organization_harbor_registry_project(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","name":"sample","registry_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.registry_projects.retrieve_organization_harbor_registry_project,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_organization_harbor_registry_project(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.registry_projects.delete_organization_harbor_registry_project,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/registry/projects/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
