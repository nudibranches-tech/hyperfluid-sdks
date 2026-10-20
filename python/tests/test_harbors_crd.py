# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateHarborCrdRequestBody

from perseid_mock import call, decode, mock


class HarborsCrdTest(unittest.TestCase):
    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"id":"00000000-0000-0000-0000-000000000000","name":"sample","namespace":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample"}',
        )
        call(
            client.harbors.crd.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateHarborCrdRequestBody, '{"name":"sample","slug":"sample"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/crd"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.harbors.crd.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "harbor_slug",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/crd/harbor_slug"
            ],
        )
