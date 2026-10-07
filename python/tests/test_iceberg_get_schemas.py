# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class IcebergGetSchemasTest(unittest.TestCase):
    def test_list_data_container_iceberg_schemas(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"cdc_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","creator_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","data_container_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","location":"sample","medallion_tier":"sample","schema_name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.iceberg_get_schemas.list_data_container_iceberg_schemas,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas"
            ],
        )
