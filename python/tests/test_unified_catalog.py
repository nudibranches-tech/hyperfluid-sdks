# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class UnifiedCatalogTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"by_catalog":{"alpha":["sample"]},"by_data_dock":{"alpha":["sample"]},"by_schema":{"alpha":["sample"]},"data_dock_counts":{"alpha":123456789},"last_updated":"2023-12-31T23:59:59.999-05:30","search_index":{"alpha":["sample"]},"tables":{"alpha":{"catalog_name":"sample","column_count":2147483647,"columns":[{"data_type":"sample","name":"sample"}],"data_dock_host":"sample","data_dock_id":"sample","data_dock_name":"sample","data_dock_port":-123456789,"data_dock_type":"sample","id":"sample","schema_name":"sample","status":"sample","table_name":"sample"}},"total_count":123456789}',
        )
        call(client.unified_catalog.retrieve)
        self.assertEqual(requests, ["GET /api/v1/unified-catalog"])
