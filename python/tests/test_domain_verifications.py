# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateDomainVerificationRequestBody

from perseid_mock import call, decode, mock


class DomainVerificationsTest(unittest.TestCase):
    def test_list_organization_domains(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}]',
        )
        call(
            client.domain_verifications.list_organization_domains,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains"],
        )

    def test_create_organization_domain(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}',
        )
        call(
            client.domain_verifications.create_organization_domain,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateDomainVerificationRequestBody, '{"apex":"sample"}'),
        )
        self.assertEqual(
            requests,
            ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains"],
        )

    def test_retrieve_organization_domain(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}',
        )
        call(
            client.domain_verifications.retrieve_organization_domain,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_organization_domain(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.domain_verifications.delete_organization_domain,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_rotate_token_organization_domain(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}',
        )
        call(
            client.domain_verifications.rotate_token_organization_domain,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6/rotate-token"
            ],
        )

    def test_verify_now_organization_domain(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"apex":"sample","createdAt":"2023-12-31T23:59:59.999-05:30","expectedTxtRecord":"sample","expectedTxtValue":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organizationId":"00000000-0000-0000-0000-000000000000","state":"pending"}',
        )
        call(
            client.domain_verifications.verify_now_organization_domain,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/domains/3fa85f64-5717-4562-b3fc-2c963f66afa6/verify-now"
            ],
        )
