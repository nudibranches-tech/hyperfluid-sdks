# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import UpdateCatalogExposureRequestBody

from perseid_mock import call, decode, mock


class SuperCatalogExposureHandlersTest(unittest.TestCase):
    def test_retrieve_data_dock_catalog_exposure(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"exposed_tables":-2147483648,"exposure_mode":"all","tables":[{"column_count":123456789,"exposed":false,"schema_name":"sample","table_name":"sample"}],"total_tables":123456789}',
        )
        call(
            client.super_catalog_exposure_handlers.retrieve_data_dock_catalog_exposure,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "catalog_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name/exposure"
            ],
        )

    def test_update_data_dock_catalog_exposure(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.super_catalog_exposure_handlers.update_data_dock_catalog_exposure,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "catalog_name",
            body=decode(
                UpdateCatalogExposureRequestBody, '{"exposure_mode":"selected"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalogs/catalog_name/exposure"
            ],
        )
