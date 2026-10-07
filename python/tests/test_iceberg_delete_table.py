# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class IcebergDeleteTableTest(unittest.TestCase):
    def test_delete_data_container_iceberg_schema_table(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.iceberg_delete_table.delete_data_container_iceberg_schema_table,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "schema_name",
            "table_name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/schema_name/tables/table_name"
            ],
        )
