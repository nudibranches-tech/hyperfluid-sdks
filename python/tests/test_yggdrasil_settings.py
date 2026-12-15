# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CatalogSettings

from perseid_mock import call, decode, mock


class YggdrasilSettingsTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(200, "application/json", '{"preset":"organisation"}')
        call(
            client.yggdrasil.settings.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/settings"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(200, "application/json", '{"preset":"organisation"}')
        call(
            client.yggdrasil.settings.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CatalogSettings, '{"preset":"organisation"}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/settings"
            ],
        )

    def test_list_history(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"at":"2023-12-31T23:59:59.999-05:30","changes":[{"field":"sample"}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","recovered":false}]',
        )
        call(
            client.yggdrasil.settings.list_history,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/settings/history"
            ],
        )
