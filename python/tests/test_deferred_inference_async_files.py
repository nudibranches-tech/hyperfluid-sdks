# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class DeferredInferenceAsyncFilesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"api_key_id":"00000000-0000-0000-0000-000000000000","bytes":9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","expires_at":"2024-03-15T10:30:45.123+02:00","filename":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","public_id":"sample","purpose":"batch_output","site":"sample","state":"uploading"}],"has_more":true}',
        )
        call(
            client.deferred_inference.async_files.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-files"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_key_id":"00000000-0000-0000-0000-000000000000","bytes":-9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","expires_at":"2024-03-15T10:30:45.123+02:00","filename":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","public_id":"sample","purpose":"batch_output","site":"sample","state":"uploading"}',
        )
        call(
            client.deferred_inference.async_files.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-files/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
