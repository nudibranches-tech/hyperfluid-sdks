# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateHfBucketRequest,
    PatchHfBucketRequest,
    ArchiveExportRequest,
    ArchiveImportRequest,
    AbortMultipartUploadRequest,
    CompleteMultipartUploadRequest,
    PrepareArchiveImportRequest,
)

from perseid_mock import call, decode, mock


class BucketsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"harbor_name":"sample","name":"sample","namespace":"sample","ready":false,"zone_id":"sample"}]',
        )
        call(client.buckets.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets"],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"harbor_name":"sample","name":"sample","namespace":"sample","ready":false,"zone_id":"sample"}',
        )
        call(
            client.buckets.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateHfBucketRequest, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets"],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"sample","freeze_writes":true,"harbor_name":"sample","name":"sample","quota_is_default":false,"ready":true,"region":"sample","s3_gateway_enabled":true,"zone_id":"sample"}',
        )
        call(
            client.buckets.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.buckets.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"harbor_name":"sample","name":"sample","namespace":"sample","ready":false,"zone_id":"sample"}',
        )
        call(
            client.buckets.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            body=decode(PatchHfBucketRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name"
            ],
        )

    def test_archive_export(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","destination_bucket_name":"sample","file_name":"sample","file_type":"application/zip","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"processing","strip_prefix":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.buckets.archive_export,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            body=decode(
                ArchiveExportRequest,
                '{"destination_bucket_name":"sample","destination_file_name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-export"
            ],
        )

    def test_archive_import(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","destination_bucket_name":"sample","file_name":"sample","file_type":"application/zip","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"processing","strip_prefix":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.buckets.archive_import,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            body=decode(
                ArchiveImportRequest,
                '{"destination_bucket_name":"sample","file_path":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import"
            ],
        )

    def test_archive_import_abort_multipart(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.buckets.archive_import_abort_multipart,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            body=decode(
                AbortMultipartUploadRequest,
                '{"bucket":"sample","key":"sample","upload_id":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/abort-multipart"
            ],
        )

    def test_archive_import_complete_multipart(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.buckets.archive_import_complete_multipart,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            body=decode(
                CompleteMultipartUploadRequest,
                '{"bucket":"sample","key":"sample","parts":[{"e_tag":"sample","part_number":-2147483648}],"upload_id":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/complete-multipart"
            ],
        )

    def test_archive_import_prepare(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"upload_type":"simple","file_path":"sample","upload_url":"sample"}',
        )
        call(
            client.buckets.archive_import_prepare,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            body=decode(
                PrepareArchiveImportRequest,
                '{"destination_bucket_name":"sample","destination_file_name":"sample","file_size":9007199254740993}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-import/prepare"
            ],
        )

    def test_archive_operations(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"bucket_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","destination_bucket_name":"sample","file_name":"sample","file_type":"application/zip","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"processing","strip_prefix":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.buckets.archive_operations,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/archive-operations"
            ],
        )

    def test_retrieve_archive_operation(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","destination_bucket_name":"sample","file_name":"sample","file_type":"application/zip","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","operation_type":"import","organization_id":"00000000-0000-0000-0000-000000000000","status":"processing","strip_prefix":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.buckets.retrieve_archive_operation,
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

    def test_download_archive_operation(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"expires_in_seconds":-9007199254740993,"url":"sample"}',
        )
        call(
            client.buckets.download_archive_operation,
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

    def test_list_credentials(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access_key":"sample","endpoint":"sample","secret_key":"sample"}',
        )
        call(
            client.buckets.list_credentials,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/credentials"
            ],
        )

    def test_list_objects(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"common_prefixes":["sample"],"is_truncated":false,"objects":[{"key":"sample","last_modified":"sample","size":9007199254740993}],"prefix":"sample"}',
        )
        call(
            client.buckets.list_objects,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/objects"
            ],
        )
