# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class BucketsArchiveOperationsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"bucket_name":"sample","bytes_done":9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","destination_bucket_name":"sample","destination_is_transit":true,"file_name":"sample","file_type":"application/zip","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","objects_done":9007199254740993,"operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"pending","strip_prefix":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}]',
        )
        call(
            client.buckets.archive_operations.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_name":"sample","bytes_done":9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","destination_bucket_name":"sample","destination_is_transit":true,"file_name":"sample","file_type":"application/zip","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","objects_done":9007199254740993,"operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"pending","strip_prefix":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.buckets.archive_operations.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_download(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"expires_in_seconds":-9007199254740993,"url":"sample"}',
        )
        call(
            client.buckets.archive_operations.download,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations/3fa85f64-5717-4562-b3fc-2c963f66afa6/download"
            ],
        )
