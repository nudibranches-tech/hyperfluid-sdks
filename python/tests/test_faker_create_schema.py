# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateFakerSchemaRequest

from perseid_mock import call, decode, mock


class FakerCreateSchemaTest(unittest.TestCase):
    def test_create_data_container_faker_schema(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.faker_create_schema.create_data_container_faker_schema,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateFakerSchemaRequest, '{"description":"sample","name":"sample"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas"
            ],
        )
