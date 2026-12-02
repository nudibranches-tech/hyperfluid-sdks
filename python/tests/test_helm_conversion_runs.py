# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import StartHelmConversionRunRequest

from perseid_mock import call, decode, mock


class HelmConversionRunsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"branch":"sample","bundle_accepted":true,"chart_path":"sample","created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","deliver":false,"engine":"local","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","output_dir":"sample","ref":"sample","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"cancelled"}]',
        )
        call(
            client.helm_conversion.runs.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"branch":"sample","bundle_accepted":true,"chart_path":"sample","created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","deliver":false,"engine":"local","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","output_dir":"sample","ref":"sample","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"cancelled"}',
        )
        call(
            client.helm_conversion.runs.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                StartHelmConversionRunRequest,
                '{"chart_path":"sample","engine":"claudeCode","repository_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"branch":"sample","bundle_accepted":true,"chart_path":"sample","created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","deliver":false,"engine":"local","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","output_dir":"sample","ref":"sample","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"cancelled"}',
        )
        call(
            client.helm_conversion.runs.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_cancel(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"branch":"sample","bundle_accepted":true,"chart_path":"sample","created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","deliver":false,"engine":"local","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","output_dir":"sample","ref":"sample","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"cancelled"}',
        )
        call(
            client.helm_conversion.runs.cancel,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel"
            ],
        )

    def test_download(self) -> None:
        client, requests = mock(200, "application/octet-stream", "sample")
        with call(
            client.helm_conversion.runs.download,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        ) as response:
            self.assertEqual(response.read(), b"sample")
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/download"
            ],
        )

    def test_list_files(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"content":"sample","path":"sample","sha256":"sample"}]',
        )
        call(
            client.helm_conversion.runs.list_files,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/helm-conversion/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/files"
            ],
        )
