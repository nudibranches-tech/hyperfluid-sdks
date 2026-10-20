# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import IssueScopedS3KeyRequest

from perseid_mock import call, decode, mock


class S3LongLivedKeysTest(unittest.TestCase):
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
