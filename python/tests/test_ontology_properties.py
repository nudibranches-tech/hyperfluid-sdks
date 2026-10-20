# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import UpdatePropertyDefinitionRequest

from perseid_mock import call, decode, mock


class OntologyPropertiesTest(unittest.TestCase):
    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.ontology.properties.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":false,"is_title":true,"object_type_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.ontology.properties.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdatePropertyDefinitionRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
