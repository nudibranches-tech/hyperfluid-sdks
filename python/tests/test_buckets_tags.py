# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetBucketTagsRequest

from perseid_mock import call, decode, mock


class BucketsTagsTest(unittest.TestCase):
    def test_update(self) -> None:
        client, requests = mock(200, "application/json", '{"managed":true}')
        call(
            client.buckets.tags.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
            body=decode(
                SetBucketTagsRequest, '{"tags":[{"key":"sample","value":"sample"}]}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/tags"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.buckets.tags.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "bucket_name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/buckets/bucket_name/tags"
            ],
        )
