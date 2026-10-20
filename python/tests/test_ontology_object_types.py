# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateObjectTypeRequest,
    UpdateObjectTypeRequest,
    CreatePropertyDefinitionRequest,
)

from perseid_mock import call, decode, mock


class OntologyObjectTypesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.ontology.object_types.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.ontology.object_types.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateObjectTypeRequest, '{"api_name":"sample","display_name":"sample"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"object_type":{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","display_name":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"},"properties":[{"api_name":"sample","created_at":"2023-12-31T23:59:59.999-05:30","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":true,"is_title":true,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
        )
        call(
            client.ontology.object_types.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.ontology.object_types.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.ontology.object_types.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateObjectTypeRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_create_property(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":false,"is_title":true,"object_type_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.ontology.object_types.create_property,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreatePropertyDefinitionRequest,
                '{"api_name":"sample","data_type":"sample","display_name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/properties"
            ],
        )
