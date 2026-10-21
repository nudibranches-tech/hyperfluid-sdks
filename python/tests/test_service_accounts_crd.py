# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateServiceAccountCrdRequestBody,
    UpdateServiceAccountCrdRequestBody,
)

from perseid_mock import call, decode, mock


class ServiceAccountsCrdTest(unittest.TestCase):
    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"iam_sa_client_id":"sample","iam_sa_credentials_path":"sample","iam_sa_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","public_client":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.service_accounts.crd.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateServiceAccountCrdRequestBody, '{"client_id":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}',
        )
        call(
            client.service_accounts.crd.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "client_id",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}',
        )
        call(
            client.service_accounts.crd.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "client_id",
            body=decode(
                UpdateServiceAccountCrdRequestBody,
                '{"enabled":true,"public_client":false,"redirect_uris":["sample"],"web_origins":["sample"]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.service_accounts.crd.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "client_id",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"
            ],
        )

    def test_rotate_secret(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}',
        )
        call(
            client.service_accounts.crd.rotate_secret,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "client_id",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id/rotate-secret"
            ],
        )
