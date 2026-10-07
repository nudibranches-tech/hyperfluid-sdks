# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateActionTypeRequest,
    UpdateActionTypeRequest,
    ExecuteActionRequest,
    ApplyOntologyProposalRequest,
    AssistantRequest,
    GenerateOntologyRequest,
    CreateLinkTypeRequest,
    UpdateLinkTypeRequest,
    CreateObjectTypeRequest,
    UpdateObjectTypeRequest,
    CreatePropertyDefinitionRequest,
    UpdatePropertyDefinitionRequest,
)

from perseid_mock import call, decode, mock


class OntologyTest(unittest.TestCase):
    def test_list_action_types(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.ontology.list_action_types,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types"
            ],
        )

    def test_create_action_type(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.ontology.create_action_type,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateActionTypeRequest,
                '{"api_name":"sample","display_name":"sample","object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","operation":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types"
            ],
        )

    def test_retrieve_action_type(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.ontology.retrieve_action_type,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_action_type(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.ontology.delete_action_type,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_action_type(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.ontology.update_action_type,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateActionTypeRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_execute_action_type(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"action_type_id":"00000000-0000-0000-0000-000000000000","executed":true,"message":"sample","operation":"sample"}',
        )
        call(
            client.ontology.execute_action_type,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ExecuteActionRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/execute"
            ],
        )

    def test_apply(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"link_types_created":-9007199254740993,"link_types_skipped":9007199254740993,"object_types_created":-9007199254740993,"object_types_skipped":9007199254740993,"properties_created":-9007199254740993,"properties_skipped":9007199254740993}',
        )
        call(
            client.ontology.apply,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                ApplyOntologyProposalRequest,
                '{"catalog":"sample","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","proposal":{"object_types":[{"api_name":"sample","backing_table":"sample","display_name":"sample","primary_key_column":"sample","properties":[{"api_name":"sample","data_type":"sample","display_name":"sample","source_column":"sample"}]}]},"schema":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            ["POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/apply"],
        )

    def test_assistant(self) -> None:
        client, requests = mock(200, "application/json", '{"answer":"sample"}')
        call(
            client.ontology.assistant,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AssistantRequest, '{"question":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/assistant"
            ],
        )

    def test_generate(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"object_types":[{"api_name":"sample","backing_table":"sample","display_name":"sample","primary_key_column":"sample","properties":[{"api_name":"sample","data_type":"sample","display_name":"sample","source_column":"sample"}]}]}',
        )
        call(
            client.ontology.generate,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                GenerateOntologyRequest,
                '{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/generate"
            ],
        )

    def test_list_link_types(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}]',
        )
        call(
            client.ontology.list_link_types,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types"
            ],
        )

    def test_create_link_type(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.ontology.create_link_type,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateLinkTypeRequest,
                '{"api_name":"sample","cardinality":"sample","display_name":"sample","source_object_type_id":"00000000-0000-0000-0000-000000000000","target_object_type_id":"00000000-0000-0000-0000-000000000000"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types"
            ],
        )

    def test_retrieve_link_type(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.ontology.retrieve_link_type,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_link_type(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.ontology.delete_link_type,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_link_type(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.ontology.update_link_type,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateLinkTypeRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_object_types(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.ontology.list_object_types,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types"
            ],
        )

    def test_create_object_type(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.ontology.create_object_type,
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

    def test_retrieve_object_type(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"object_type":{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","display_name":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"},"properties":[{"api_name":"sample","created_at":"2023-12-31T23:59:59.999-05:30","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":true,"is_title":true,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
        )
        call(
            client.ontology.retrieve_object_type,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_object_type(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.ontology.delete_object_type,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_object_type(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.ontology.update_object_type,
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

    def test_list_object_type_instances(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"has_more":false,"instances":[{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}],"limit":-9007199254740993,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","offset":-9007199254740993}',
        )
        call(
            client.ontology.list_object_type_instances,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances"
            ],
        )

    def test_retrieve_object_type_instance(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
        )
        call(
            client.ontology.retrieve_object_type_instance,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "primary_key",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances/primary_key"
            ],
        )

    def test_retrieve_object_type_instance_link(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"has_more":false,"instances":[{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}],"limit":-9007199254740993,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","offset":-9007199254740993}',
        )
        call(
            client.ontology.retrieve_object_type_instance_link,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "primary_key",
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances/primary_key/links/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_create_object_type_property(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":false,"is_title":true,"object_type_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.ontology.create_object_type_property,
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

    def test_delete_property(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.ontology.delete_property,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_property(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":false,"is_title":true,"object_type_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.ontology.update_property,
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
