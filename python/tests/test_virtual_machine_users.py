# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateVirtualMachineUserCrdRequestBody,
    PatchVirtualMachineUserRequestBody,
)

from perseid_mock import call, decode, mock


class VirtualMachineUsersTest(unittest.TestCase):
    def test_list_organization_virtual_machine_users(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","has_password":true,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","username":"sample","virtual_machine_id":"00000000-0000-0000-0000-000000000000"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.virtual_machine_users.list_organization_virtual_machine_users,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users"
            ],
        )

    def test_create_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","has_password":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","username":"sample","virtual_machine_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
        )
        call(
            client.virtual_machine_users.create_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateVirtualMachineUserCrdRequestBody, '{"username":"sample"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/crd"
            ],
        )

    def test_list_organization_virtual_machine_users_tags(self) -> None:
        client, requests = mock(200, "application/json", '{"tags":["sample"]}')
        call(
            client.virtual_machine_users.list_organization_virtual_machine_users_tags,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/tags"
            ],
        )

    def test_retrieve_organization_virtual_machine_user(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","has_password":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","username":"sample","virtual_machine_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
        )
        call(
            client.virtual_machine_users.retrieve_organization_virtual_machine_user,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_organization_virtual_machine_user(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","has_password":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00","username":"sample","virtual_machine_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
        )
        call(
            client.virtual_machine_users.update_organization_virtual_machine_user,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PatchVirtualMachineUserRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_organization_virtual_machine_user_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.virtual_machine_users.delete_organization_virtual_machine_user_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )
