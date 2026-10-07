# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class IcebergGetTablesTest(unittest.TestCase):
    def test_list_data_container_iceberg_tables(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"annotations":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ddl_statement":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","medallion_tier":"sample","schema_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","schema_name":"sample","source":"crd","table_name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.iceberg_get_tables.list_data_container_iceberg_tables,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables"
            ],
        )
