# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import AddUser, CreateUser

from perseid_mock import call, decode, mock


class HandlersTest(unittest.TestCase):
    def test_delete_data_container(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.handlers.delete_data_container,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["DELETE /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_create_organization_user(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","email":"alice@example.com","first_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_name":"sample"}',
        )
        call(
            client.handlers.create_organization_user,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AddUser, '{"email":"alice@example.com"}'),
        )
        self.assertEqual(
            requests,
            ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users"],
        )

    def test_delete_organization_user(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.handlers.delete_organization_user,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_create_user(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","email":"alice@example.com","first_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_name":"sample"}',
        )
        call(
            client.handlers.create_user,
            body=decode(
                CreateUser,
                '{"email":"alice@example.com","first_name":"sample","last_name":"sample","oauth_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/users"])
