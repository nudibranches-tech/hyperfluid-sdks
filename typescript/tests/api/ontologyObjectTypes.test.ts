// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateObjectTypeRequestSerializer,
  UpdateObjectTypeRequestSerializer,
  CreatePropertyDefinitionRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("ontology.object_types.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.ontology.objectTypes.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types",
  ]);
});

test("ontology.object_types.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.objectTypes.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateObjectTypeRequestSerializer.parse(
      parseJson('{"api_name":"sample","display_name":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types",
  ]);
});

test("ontology.object_types.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"object_type":{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","display_name":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"},"properties":[{"api_name":"sample","created_at":"2023-12-31T23:59:59.999-05:30","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":true,"is_title":true,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
  });
  await client.ontology.objectTypes.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.object_types.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.ontology.objectTypes.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.object_types.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.objectTypes.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateObjectTypeRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.object_types.create_property", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":false,"is_title":true,"object_type_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.objectTypes.createProperty(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreatePropertyDefinitionRequestSerializer.parse(
      parseJson('{"api_name":"sample","data_type":"sample","display_name":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/properties",
  ]);
});
