// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateLinkTypeRequestSerializer,
  UpdateLinkTypeRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("ontology.link_types.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}]',
  });
  await client.ontology.linkTypes.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types",
  ]);
});

test("ontology.link_types.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.ontology.linkTypes.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateLinkTypeRequestSerializer.parse(
      parseJson(
        '{"api_name":"sample","cardinality":"sample","display_name":"sample","source_object_type_id":"00000000-0000-0000-0000-000000000000","target_object_type_id":"00000000-0000-0000-0000-000000000000"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types",
  ]);
});

test("ontology.link_types.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.ontology.linkTypes.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.link_types.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.ontology.linkTypes.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.link_types.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.ontology.linkTypes.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateLinkTypeRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
