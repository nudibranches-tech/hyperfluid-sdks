# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateDataDockCatalogRequest, PatchDataDockCatalogRequest

from perseid_mock import call, decode, mock


class SuperCatalogHandlersTest(unittest.TestCase):
    def test_list_data_dock_catalogs(self) -> None:
        client, requests = mock(
            200, "application/json", '[{"kind":"sample","name":"sample"}]'
        )
        call(
            client.super_catalog_handlers.list_data_dock_catalogs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs"],
        )

    def test_create_data_dock_catalog(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"catalog_name":"sample","data_dock_slug":"sample"}',
        )
        call(
            client.super_catalog_handlers.create_data_dock_catalog,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateDataDockCatalogRequest, '{"kind":"Tpcds","name":"sample"}'
            ),
        )
        self.assertEqual(
            requests,
            ["POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs"],
        )

    def test_delete_data_dock_catalog(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.super_catalog_handlers.delete_data_dock_catalog,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "catalog_name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name"
            ],
        )

    def test_update_data_dock_catalog(self) -> None:
        client, requests = mock(
            200, "application/json", '{"kind":"sample","name":"sample"}'
        )
        call(
            client.super_catalog_handlers.update_data_dock_catalog,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "catalog_name",
            body=decode(PatchDataDockCatalogRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name"
            ],
        )
