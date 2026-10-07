# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import UpdateFakerTableRequest

from perseid_mock import call, decode, mock


class FakerUpdateTableTest(unittest.TestCase):
    def test_update_data_container_faker_table(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","fields":[{"field_type":"sample","name":"sample"}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.faker_update_table.update_data_container_faker_table,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                UpdateFakerTableRequest,
                '{"fields":[{"field_type":"sample","name":"sample"}]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
