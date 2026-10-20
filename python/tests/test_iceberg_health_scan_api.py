# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class IcebergHealthScanApiTest(unittest.TestCase):
    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"scan":{"data_container_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","tables_failed":2147483647,"tables_scanned":-123456789}}',
        )
        call(
            client.iceberg_health.scan.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan"
            ],
        )

    def test_retrieve_latest(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","started_at":"2023-12-31T23:59:59.999-05:30","status":"sample","tables_failed":-123456789,"tables_scanned":123456789}',
        )
        call(
            client.iceberg_health.scan.retrieve_latest,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-containers/3fa85f64-5717-4562-b3fc-2c963f66afa6/health/scan/latest"
            ],
        )
