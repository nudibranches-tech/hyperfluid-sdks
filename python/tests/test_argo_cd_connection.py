# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import PutArgocdConnectionRequest, TestArgocdConnectionRequest

from perseid_mock import call, decode, mock


class ArgoCdConnectionTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"open_records":[{"argo_instance":"sample","at":"2024-03-15T10:30:45.123+02:00","by_name":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"pause"}],"project":"sample","project_warnings":[{"kind":"destination_outside_environments","namespace":"sample"}],"token_last4":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","url":"sample"}',
        )
        call(
            client.argo_cd.connection.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"open_records":[{"argo_instance":"sample","at":"2024-03-15T10:30:45.123+02:00","by_name":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"pause"}],"project":"sample","project_warnings":[{"kind":"destination_outside_environments","namespace":"sample"}],"token_last4":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","url":"sample"}',
        )
        call(
            client.argo_cd.connection.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                PutArgocdConnectionRequest, '{"project":"sample","url":"sample"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.argo_cd.connection.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection"
            ],
        )

    def test_test(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"ok":false,"project_warnings":[{"kind":"destination_outside_environments","namespace":"sample"}],"visible_applications":-123456789}',
        )
        call(
            client.argo_cd.connection.test,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(TestArgocdConnectionRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection/test"
            ],
        )
