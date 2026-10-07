# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CloneIcebergTableRequestBody

from perseid_mock import call, decode, mock


class CrateHfConsoleInboundHttpHandlersDataContainersIcebergCloneTableTest(
    unittest.TestCase
):
    def test_tables_clone_data_container_iceberg(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.crate_hf_console_inbound_http_handlers_data_containers_iceberg_clone_table.tables_clone_data_container_iceberg,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CloneIcebergTableRequestBody,
                '{"source_schema_name":"sample","source_table_name":"sample","target_schema_name":"sample","target_table_name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/clone"
            ],
        )
