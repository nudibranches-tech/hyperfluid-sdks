# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    RegisterHelmConversionRepositoryRequest,
    HelmConversionPullRequestsRequest,
)

from perseid_mock import call, decode, mock


class HelmConversionRepositoriesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"allow_pull_requests":true,"attested_at":"2023-12-31T23:59:59.999-05:30","attested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","clone_secret_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","default_ref":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","provider":"gitlab","url":"sample"}]',
        )
        call(
            client.helm_conversion.repositories.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/repositories"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allow_pull_requests":true,"attested_at":"2023-12-31T23:59:59.999-05:30","attested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","clone_secret_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","default_ref":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","provider":"gitlab","url":"sample"}',
        )
        call(
            client.helm_conversion.repositories.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                RegisterHelmConversionRepositoryRequest,
                '{"attestation":false,"clone_secret_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","default_ref":"sample","provider":"gitlab","url":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/repositories"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.helm_conversion.repositories.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_pull_requests(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allow_pull_requests":true,"attested_at":"2023-12-31T23:59:59.999-05:30","attested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","clone_secret_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","default_ref":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","provider":"gitlab","url":"sample"}',
        )
        call(
            client.helm_conversion.repositories.update_pull_requests,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(HelmConversionPullRequestsRequest, '{"allow":false}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6/pull-requests"
            ],
        )
