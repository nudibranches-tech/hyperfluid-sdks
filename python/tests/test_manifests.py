# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import ApplyManifestsRequest

from perseid_mock import call, decode, mock


class ManifestsTest(unittest.TestCase):
    def test_apply(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"results":[{"index":-9007199254740993,"outcome":"refused"}]}',
        )
        call(
            client.manifests.apply,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ApplyManifestsRequest, '{"documents":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/manifests/apply"
            ],
        )
