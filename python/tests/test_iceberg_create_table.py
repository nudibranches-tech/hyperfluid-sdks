# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateIcebergTableMetadataRequest

from perseid_mock import call, decode, mock


class IcebergCreateTableTest(unittest.TestCase):
    def test_create_data_container_iceberg_table(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","creator_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ddl_statement":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","schema_id":"00000000-0000-0000-0000-000000000000","table_name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.iceberg_create_table.create_data_container_iceberg_table,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateIcebergTableMetadataRequest,
                '{"description":"sample","schema_id":"00000000-0000-0000-0000-000000000000","table_name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables"
            ],
        )
