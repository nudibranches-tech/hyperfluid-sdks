# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import ApplyStyle

from perseid_mock import call, decode, mock


class YggdrasilProductsStyleTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(200, "application/json", '{"theme_modified":true}')
        call(
            client.yggdrasil.products.style.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/style"
            ],
        )

    def test_apply(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"change":{"id":"00000000-0000-0000-0000-000000000000","number":-123456789},"created":false,"ui_upgraded":true,"version":-2147483648}',
        )
        call(
            client.yggdrasil.products.style.apply,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ApplyStyle, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/style/apply"
            ],
        )
