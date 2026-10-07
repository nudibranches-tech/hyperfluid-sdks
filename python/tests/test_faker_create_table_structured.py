# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateFakerTableStructuredRequest

from perseid_mock import call, decode, mock


class FakerCreateTableStructuredTest(unittest.TestCase):
    def test_create_faker_table_structured(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","fields":[{"field_type":"sample","name":"sample"}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.faker_create_table_structured.create_faker_table_structured,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateFakerTableStructuredRequest,
                '{"fields":[{"field_type":"sample","name":"sample"}],"table_name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables/structured"
            ],
        )
