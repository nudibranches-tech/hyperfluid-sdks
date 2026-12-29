# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class FlinkArtifactsTest(unittest.TestCase):
    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.flink_artifacts.delete, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            ["DELETE /api/v1/flink-artifacts/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","sha256":"sample","size_bytes":9007199254740993,"version":"sample"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.flink_artifacts.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/flink-artifacts"
            ],
        )
