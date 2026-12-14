# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateReleaseRequest

from perseid_mock import call, decode, mock


class YggdrasilProductsReleasesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","patch":-123456789,"spec_version":123456789,"stage":"signed_off","status":"released"}]',
        )
        call(
            client.yggdrasil.products.releases.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/releases"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"describe","number":123456789,"title":"sample"}],"check_plans":[{"example":"sample","state":"unwritten","steps":[{"expect_status":-2147483648,"method":"sample","path":"sample"}]}],"checks":[{"content":"sample","path":"sample"}],"contributors":["00000000-0000-0000-0000-000000000000"],"digests":{"alpha":"sample"},"examples":["sample"],"next":{"step":"write_needs","who":[{"kind":"user"}]},"pins":[{"action":"return","at":"2024-03-15T10:30:45.123+02:00","environment":"staging","id":"00000000-0000-0000-0000-000000000000","release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"release":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","patch":-123456789,"spec_version":123456789,"stage":"signed_off","status":"running"},"unreviewed_commits":[{"from":"sample","to":"sample"}]}',
        )
        call(
            client.yggdrasil.products.releases.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateReleaseRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/releases"
            ],
        )
