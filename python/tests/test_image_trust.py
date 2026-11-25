# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import DigestSignaturesRequest

from perseid_mock import call, decode, mock


class ImageTrustTest(unittest.TestCase):
    def test_create_digest(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"signatures":[{"digest":"sample","signed":false,"signers":["sample"]}]}',
        )
        call(
            client.image_trust.create_digest,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(DigestSignaturesRequest, '{"digests":["sample"]}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-trust/digests"
            ],
        )
