# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import IssueS3KeyRequest, IssueScopedS3KeyRequest

from perseid_mock import call, decode, mock


class S3LongLivedKeysTest(unittest.TestCase):
    def test_list_harbor_s3_keys(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"access_key_id":"sample","active":true,"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_generated":false,"is_platform_managed":true,"key_epoch":-123456789,"permissions":["sample"],"scopes":["sample"],"subject":"sample","tenant":"sample"}]',
        )
        call(
            client.s3_long_lived_keys.list_harbor_s3_keys,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys"],
        )

    def test_create_harbor_s3_key(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access_key_id":"sample","endpoint":"sample","id":"00000000-0000-0000-0000-000000000000","key_epoch":123456789,"region":"sample","secret_access_key":"sample","tenant":"sample"}',
        )
        call(
            client.s3_long_lived_keys.create_harbor_s3_key,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                IssueS3KeyRequest,
                '{"service_account_id":"00000000-0000-0000-0000-000000000000"}',
            ),
        )
        self.assertEqual(
            requests,
            ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys"],
        )

    def test_revoke_s3_key(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"also_revoked":["sample"],"effective_within_seconds":123456789,"id":"00000000-0000-0000-0000-000000000000","revoked_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.s3_long_lived_keys.revoke_s3_key,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/s3-keys/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_create_harbor_scoped_s3_key(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"access_key_id":"sample","endpoint":"sample","id":"00000000-0000-0000-0000-000000000000","key_epoch":123456789,"permissions":["sample"],"region":"sample","scopes":["sample"],"secret_access_key":"sample","service_account_client_id":"sample","service_account_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","tenant":"sample"}',
        )
        call(
            client.s3_long_lived_keys.create_harbor_scoped_s3_key,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                IssueScopedS3KeyRequest,
                '{"permissions":["sample"],"scopes":[{"bucket":"sample"}]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/scoped-s3-keys"
            ],
        )
