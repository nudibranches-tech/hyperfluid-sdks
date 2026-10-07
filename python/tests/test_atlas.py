# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import AtlasAssistantRequest, AtlasSaveEntry, AtlasSearchRequest

from perseid_mock import call, decode, mock


class AtlasTest(unittest.TestCase):
    def test_retrieve_organization_doc_article(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"capability_ids":["sample"],"id":"sample","kind":"sample","locale":"sample","path":"sample","personas":["sample"],"reading_minutes":-123456789,"related":["sample"],"services":["sample"],"source_paths":["sample"],"summary":"sample","title":"sample","verification":{"reviewed_at":"sample","runtime_verified":true,"status":"sample"},"markdown":"sample"}',
        )
        call(
            client.atlas.retrieve_organization_doc_article,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "doc_id",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/articles/doc_id"
            ],
        )

    def test_retrieve_organization_doc_asset(self) -> None:
        client, requests = mock(200, "application/octet-stream", "sample")
        call(
            client.atlas.retrieve_organization_doc_asset,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "asset_id",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/assets/asset_id"
            ],
        )

    def test_docs_assistant_organization(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"answer":"sample","sources":[{"document_id":"sample","excerpt":"sample","section_id":"sample","title":"sample"}],"status":"no_sources"}',
        )
        call(
            client.atlas.docs_assistant_organization,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AtlasAssistantRequest, '{"question":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/assistant"
            ],
        )

    def test_update_organization_doc_entry(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"expected_revision":9007199254740993,"kind":"progress","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_id":"00000000-0000-0000-0000-000000000000","revision":9007199254740993,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.atlas.update_organization_doc_entry,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                AtlasSaveEntry,
                '{"expected_revision":9007199254740993,"kind":"progress"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_organization_doc_entry_history(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"content":{"expected_revision":9007199254740993,"kind":"collection"},"created_at":"2023-12-31T23:59:59.999-05:30","revision":9007199254740993}]',
        )
        call(
            client.atlas.list_organization_doc_entry_history,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6/history"
            ],
        )

    def test_retrieve_organization_docs_manifest(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"articles":[{"capability_ids":["sample"],"id":"sample","kind":"sample","locale":"sample","path":"sample","personas":["sample"],"reading_minutes":-123456789,"related":["sample"],"services":["sample"],"source_paths":["sample"],"summary":"sample","title":"sample","verification":{"reviewed_at":"sample","runtime_verified":true,"status":"sample"}}],"personas":[{"id":"sample","label":{"en":"sample","fr":"sample"},"summary":{"en":"sample","fr":"sample"}}],"schema_version":-2147483648,"version":"sample"}',
        )
        call(
            client.atlas.retrieve_organization_docs_manifest,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/manifest"
            ],
        )

    def test_list_organization_docs(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"caller_id":"00000000-0000-0000-0000-000000000000","can_publish":true,"entries":[{"expected_revision":9007199254740993,"kind":"note","id":"00000000-0000-0000-0000-000000000000","owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","revision":-9007199254740993,"updated_at":"2024-03-15T10:30:45.123+02:00"}]}',
        )
        call(
            client.atlas.list_organization_docs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/me"],
        )

    def test_docs_search_organization(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"organization_content_available":false,"query":"sample","results":[{"doc_id":"sample","excerpt":"sample","kind":"sample","locale":"sample","score":2147483647,"section_id":"sample","summary":"sample","title":"sample"}],"total":9007199254740993}',
        )
        call(
            client.atlas.docs_search_organization,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AtlasSearchRequest, '{"query":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/search"
            ],
        )
