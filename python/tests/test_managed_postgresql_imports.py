# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    AbortManagedPostgresqlImportUploadRequestBody,
    CompleteManagedPostgresqlImportUploadRequestBody,
    CreateManagedPostgresqlImportCrdRequestBody,
    PrepareManagedPostgresqlImportUploadRequestBody,
)

from perseid_mock import call, decode, mock


class ManagedPostgresqlImportsTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_name":"sample","compression":"none","created_at":"2024-03-15T10:30:45.123+02:00","db_username":"sample","file_name":"sample","format":"tar","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","name":"sample","object_key":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"Restoring","size_bytes":9007199254740993,"slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.managed_postgresql_imports.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_name":"sample","cluster_name":"sample","compression":"none","conditions":[{"message":"sample","reason":"sample","status":"sample","type":"sample"}],"file_name":"sample","format":"tar","object_key":"sample","size_bytes":-9007199254740993,"user_name":"sample"}',
        )
        call(
            client.managed_postgresql_imports.retrieve_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.managed_postgresql_imports.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_list_logs(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"containers":[{"container":"sample","lines":["sample"]}]}',
        )
        call(
            client.managed_postgresql_imports.list_logs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresql-imports/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"
            ],
        )

    def test_list_organization_managed_postgresql_imports(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"bucket_name":"sample","compression":"gzip","created_at":"2024-03-15T10:30:45.123+02:00","db_username":"sample","file_name":"sample","format":"plain","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","name":"sample","object_key":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"Deleting","size_bytes":-9007199254740993,"slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.managed_postgresql_imports.list_organization_managed_postgresql_imports,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports"
            ],
        )

    def test_imports_abort_multipart_organization_managed_postgresql(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.managed_postgresql_imports.imports_abort_multipart_organization_managed_postgresql,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                AbortManagedPostgresqlImportUploadRequestBody,
                '{"bucket_name":"sample","object_key":"sample","upload_id":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/abort-multipart"
            ],
        )

    def test_complete_upload(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.managed_postgresql_imports.complete_upload,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CompleteManagedPostgresqlImportUploadRequestBody,
                '{"bucket_name":"sample","object_key":"sample","parts":[{"e_tag":"sample","part_number":-2147483648}],"upload_id":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/complete-multipart"
            ],
        )

    def test_create_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_name":"sample","compression":"none","created_at":"2024-03-15T10:30:45.123+02:00","db_username":"sample","file_name":"sample","format":"tar","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","managed_postgresql_id":"00000000-0000-0000-0000-000000000000","name":"sample","object_key":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"Restoring","size_bytes":9007199254740993,"slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.managed_postgresql_imports.create_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateManagedPostgresqlImportCrdRequestBody,
                '{"bucket_name":"sample","format":"custom","managed_postgresql_user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_key":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/crd"
            ],
        )

    def test_imports_prepare_upload_organization_managed_postgresql(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_name":"sample","expires_at":"2024-03-15T10:30:45.123+02:00","file_name":"sample","object_key":"sample","upload":{"upload_type":"simple","upload_url":"sample"}}',
        )
        call(
            client.managed_postgresql_imports.imports_prepare_upload_organization_managed_postgresql,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                PrepareManagedPostgresqlImportUploadRequestBody,
                '{"bucket_name":"sample","file_name":"sample","size_bytes":-9007199254740993}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/imports/prepare-upload"
            ],
        )
