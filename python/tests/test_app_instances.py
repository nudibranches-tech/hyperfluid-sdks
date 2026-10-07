# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateAppInstanceCrdRequestBody,
    PatchAppInstanceRequestBody,
)

from perseid_mock import call, decode, mock


class AppInstancesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"components":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"phase":"sample","slug":"sample","tags":["sample"],"template_name":"sample","template_version":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.app_instances.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances"
            ],
        )

    def test_create_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"components":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"phase":"sample","slug":"sample","tags":["sample"],"template_name":"sample","template_version":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.app_instances.create_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateAppInstanceCrdRequestBody,
                '{"slug":"sample","template_name":"sample","template_version":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances/crd"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"components":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"phase":"sample","slug":"sample","tags":["sample"],"template_name":"sample","template_version":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.app_instances.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "slug",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances/slug"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"components":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"phase":"sample","slug":"sample","tags":["sample"],"template_name":"sample","template_version":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.app_instances.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "slug",
            body=decode(PatchAppInstanceRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances/slug"
            ],
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.app_instances.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "slug",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/app-instances/slug/crd"
            ],
        )
