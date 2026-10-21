# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    ApplyOntologyProposalRequest,
    AssistantRequest,
    GenerateOntologyRequest,
)

from perseid_mock import call, decode, mock


class OntologyTest(unittest.TestCase):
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
