# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class IcebergGetTableColumnsTest(unittest.TestCase):
    def test_list_data_container_iceberg_schema_table_columns(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"data_type":"sample","name":"sample","nullable":true}]',
        )
        call(
            client.iceberg_get_table_columns.list_data_container_iceberg_schema_table_columns,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "schema_name",
            "table_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/schema_name/tables/table_name/columns"
            ],
        )
