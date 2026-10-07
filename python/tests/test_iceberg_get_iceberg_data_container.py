# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class IcebergGetIcebergDataContainerTest(unittest.TestCase):
    def test_retrieve_data_container_iceberg(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data_dock_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","s3_bucket":"sample"}',
        )
        call(
            client.iceberg_get_iceberg_data_container.retrieve_data_container_iceberg,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
