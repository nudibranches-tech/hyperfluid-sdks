# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateServiceAccountCrdRequestBody,
    UpdateServiceAccountCrdRequestBody,
    SetServiceAccountAttributesRequest,
    AddServiceAccountAttributeRequest,
)

from perseid_mock import call, decode, mock


class ServiceAccountsTest(unittest.TestCase):
    def test_create_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"iam_sa_client_id":"sample","iam_sa_credentials_path":"sample","iam_sa_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","public_client":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.service_accounts.create_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateServiceAccountCrdRequestBody, '{"client_id":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd"
            ],
        )

    def test_retrieve_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}',
        )
        call(
            client.service_accounts.retrieve_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "client_id",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"
            ],
        )

    def test_update_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}',
        )
        call(
            client.service_accounts.update_crd,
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

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.service_accounts.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "client_id",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"
            ],
        )

    def test_rotate_secret_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"client_id":"sample","direct_access_grants_enabled":false,"enabled":true,"public_client":false,"ready":true,"redirect_uris":["sample"],"secret_rotation_pending":true,"service_accounts_enabled":false,"web_origins":["sample"]}',
        )
        call(
            client.service_accounts.rotate_secret_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "client_id",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id/rotate-secret"
            ],
        )

    def test_list_attributes(self) -> None:
        client, requests = mock(200, "application/json", '{"attributes":["sample"]}')
        call(
            client.service_accounts.list_attributes,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"
            ],
        )

    def test_update_attributes(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.service_accounts.update_attributes,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                SetServiceAccountAttributesRequest, '{"attributes":["sample"]}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"
            ],
        )

    def test_create_attribute(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.service_accounts.create_attribute,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AddServiceAccountAttributeRequest, '{"attribute":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"
            ],
        )

    def test_delete_attribute(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.service_accounts.delete_attribute,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "attribute",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes/attribute"
            ],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"service_accounts":[{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"iam_sa_client_id":"sample","iam_sa_credentials_path":"sample","iam_sa_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","public_client":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
        )
        call(client.service_accounts.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts"],
        )

    def test_download(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_url":"sample","auth_uri":"sample","client_id":"sample","client_secret":"sample","issuer":"sample","org":"sample","org_id":"00000000-0000-0000-0000-000000000000","token_uri":"sample"}',
        )
        call(
            client.service_accounts.download,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/download"
            ],
        )
