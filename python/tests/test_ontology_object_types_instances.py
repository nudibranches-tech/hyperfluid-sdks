# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class OntologyObjectTypesInstancesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"has_more":false,"instances":[{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}],"limit":-9007199254740993,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","offset":-9007199254740993}',
        )
        call(
            client.ontology.object_types.instances.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
        )
        call(
            client.ontology.object_types.instances.retrieve,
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

    def test_retrieve_link(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"has_more":false,"instances":[{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}],"limit":-9007199254740993,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","offset":-9007199254740993}',
        )
        call(
            client.ontology.object_types.instances.retrieve_link,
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
