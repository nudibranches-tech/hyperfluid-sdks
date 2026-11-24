# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class BucketsObjectsVersionsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"common_prefixes":["sample"],"is_truncated":true,"prefix":"sample","versions":[{"is_delete_marker":true,"is_latest":true,"key":"sample","last_modified":"sample","version_id":"sample"}]}',
        )
        call(
            client.buckets.objects.versions.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/objects/versions"
            ],
        )
