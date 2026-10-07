// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  AtlasAssistantRequestSerializer,
  AtlasSaveEntrySerializer,
  AtlasSearchRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("atlas.retrieve_organization_doc_article", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"capability_ids":["sample"],"id":"sample","kind":"sample","locale":"sample","path":"sample","personas":["sample"],"reading_minutes":-123456789,"related":["sample"],"services":["sample"],"source_paths":["sample"],"summary":"sample","title":"sample","verification":{"reviewed_at":"sample","runtime_verified":true,"status":"sample"},"markdown":"sample"}',
  });
  await client.atlas.retrieveOrganizationDocArticle(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "doc_id"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/articles/doc_id",
  ]);
});

test("atlas.retrieve_organization_doc_asset", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/octet-stream",
    body: "sample",
  });
  await client.atlas.retrieveOrganizationDocAsset(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "asset_id"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/assets/asset_id",
  ]);
});

test("atlas.docs_assistant_organization", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"answer":"sample","sources":[{"document_id":"sample","excerpt":"sample","section_id":"sample","title":"sample"}],"status":"no_sources"}',
  });
  await client.atlas.docsAssistantOrganization(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AtlasAssistantRequestSerializer.parse(parseJson('{"question":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/assistant",
  ]);
});

test("atlas.update_organization_doc_entry", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"expected_revision":9007199254740993,"kind":"progress","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owner_id":"00000000-0000-0000-0000-000000000000","revision":9007199254740993,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.atlas.updateOrganizationDocEntry(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AtlasSaveEntrySerializer.parse(
      parseJson('{"expected_revision":9007199254740993,"kind":"progress"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("atlas.list_organization_doc_entry_history", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"content":{"expected_revision":9007199254740993,"kind":"collection"},"created_at":"2023-12-31T23:59:59.999-05:30","revision":9007199254740993}]',
  });
  await client.atlas.listOrganizationDocEntryHistory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/entries/3fa85f64-5717-4562-b3fc-2c963f66afa6/history",
  ]);
});

test("atlas.retrieve_organization_docs_manifest", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"articles":[{"capability_ids":["sample"],"id":"sample","kind":"sample","locale":"sample","path":"sample","personas":["sample"],"reading_minutes":-123456789,"related":["sample"],"services":["sample"],"source_paths":["sample"],"summary":"sample","title":"sample","verification":{"reviewed_at":"sample","runtime_verified":true,"status":"sample"}}],"personas":[{"id":"sample","label":{"en":"sample","fr":"sample"},"summary":{"en":"sample","fr":"sample"}}],"schema_version":-2147483648,"version":"sample"}',
  });
  await client.atlas.retrieveOrganizationDocsManifest(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/manifest",
  ]);
});

test("atlas.list_organization_docs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"caller_id":"00000000-0000-0000-0000-000000000000","can_publish":true,"entries":[{"expected_revision":9007199254740993,"kind":"note","id":"00000000-0000-0000-0000-000000000000","owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","revision":-9007199254740993,"updated_at":"2024-03-15T10:30:45.123+02:00"}]}',
  });
  await client.atlas.listOrganizationDocs("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/me",
  ]);
});

test("atlas.docs_search_organization", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"organization_content_available":false,"query":"sample","results":[{"doc_id":"sample","excerpt":"sample","kind":"sample","locale":"sample","score":2147483647,"section_id":"sample","summary":"sample","title":"sample"}],"total":9007199254740993}',
  });
  await client.atlas.docsSearchOrganization(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AtlasSearchRequestSerializer.parse(parseJson('{"query":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/docs/search",
  ]);
});
