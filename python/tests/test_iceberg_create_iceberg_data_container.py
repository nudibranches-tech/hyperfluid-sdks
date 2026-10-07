# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from hyperfluid.models import CreateIcebergDataContainerRequestBody

from perseid_mock import call, decode, mock


class IcebergCreateIcebergDataContainerTest(unittest.TestCase):
    def test_create_iceberg_data_container(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data_dock_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","name":"sample"}',
        )
        call(
            client.iceberg_create_iceberg_data_container.create_iceberg_data_container,
            body=decode(
                CreateIcebergDataContainerRequestBody,
                '{"data_dock_id":"00000000-0000-0000-0000-000000000000","name":"sample","s3_bucket":"sample"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/data-containers/iceberg"])
