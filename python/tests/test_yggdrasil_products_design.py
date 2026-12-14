# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import DesignUpgradeRequest

from perseid_mock import call, decode, mock


class YggdrasilProductsDesignTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"checks":[{"check":"sample","findings":-123456789,"ran":false}],"features":[{"name":"sample"}],"issues":["sample"],"languages":["sample"],"roles":[{"id":"sample","name":"sample"}],"screens":[{"components":[{"marker":"sample","name":"sample","origin":"custom"}],"failed":-123456789,"findings":2147483647,"id":"sample","journeys":[{"journey":"sample","step":-2147483648,"title":"sample"}],"key":"sample","purpose":"sample","roles":["sample"],"serves":["sample"],"states":[{"findings":[{"check":"sample","message":"sample","width":123456789}],"renders":[{"width":2147483647}],"state":"sample"}],"title":"sample","widths":[-2147483648]}],"source":{"commit_sha":"sample","places":["preview"],"version":2147483647},"sources":[{"places":["staging"],"version":-2147483648}],"translations":[{"language":"sample","screens":["sample"]}]}',
        )
        call(
            client.yggdrasil.products.design.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/design"
            ],
        )

    def test_upgrade(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"change":{"id":"00000000-0000-0000-0000-000000000000","number":-2147483648},"from":"sample","run_id":"00000000-0000-0000-0000-000000000000","to":"sample"}',
        )
        call(
            client.yggdrasil.products.design.upgrade,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(DesignUpgradeRequest, '{"target":"template"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/design/upgrade"
            ],
        )
