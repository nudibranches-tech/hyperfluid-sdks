// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateActionTypeRequestSerializer,
  UpdateActionTypeRequestSerializer,
  ExecuteActionRequestSerializer,
  ApplyOntologyProposalRequestSerializer,
  AssistantRequestSerializer,
  GenerateOntologyRequestSerializer,
  CreateLinkTypeRequestSerializer,
  UpdateLinkTypeRequestSerializer,
  CreateObjectTypeRequestSerializer,
  UpdateObjectTypeRequestSerializer,
  CreatePropertyDefinitionRequestSerializer,
  UpdatePropertyDefinitionRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("ontology.list_action_types", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.ontology.listActionTypes("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types",
  ]);
});

test("ontology.create_action_type", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.createActionType(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateActionTypeRequestSerializer.parse(
      parseJson(
        '{"api_name":"sample","display_name":"sample","object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","operation":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types",
  ]);
});

test("ontology.retrieve_action_type", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.retrieveActionType(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.delete_action_type", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.ontology.deleteActionType(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.update_action_type", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.updateActionType(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateActionTypeRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.execute_action_type", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"action_type_id":"00000000-0000-0000-0000-000000000000","executed":true,"message":"sample","operation":"sample"}',
  });
  await client.ontology.executeActionType(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ExecuteActionRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/execute",
  ]);
});

test("ontology.apply", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"link_types_created":-9007199254740993,"link_types_skipped":9007199254740993,"object_types_created":-9007199254740993,"object_types_skipped":9007199254740993,"properties_created":-9007199254740993,"properties_skipped":9007199254740993}',
  });
  await client.ontology.apply(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ApplyOntologyProposalRequestSerializer.parse(
      parseJson(
        '{"catalog":"sample","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","proposal":{"object_types":[{"api_name":"sample","backing_table":"sample","display_name":"sample","primary_key_column":"sample","properties":[{"api_name":"sample","data_type":"sample","display_name":"sample","source_column":"sample"}]}]},"schema":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/apply",
  ]);
});

test("ontology.assistant", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"answer":"sample"}',
  });
  await client.ontology.assistant(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AssistantRequestSerializer.parse(parseJson('{"question":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/assistant",
  ]);
});

test("ontology.generate", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"object_types":[{"api_name":"sample","backing_table":"sample","display_name":"sample","primary_key_column":"sample","properties":[{"api_name":"sample","data_type":"sample","display_name":"sample","source_column":"sample"}]}]}',
  });
  await client.ontology.generate(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    GenerateOntologyRequestSerializer.parse(
      parseJson('{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/generate",
  ]);
});

test("ontology.list_link_types", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}]',
  });
  await client.ontology.listLinkTypes("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types",
  ]);
});

test("ontology.create_link_type", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.ontology.createLinkType(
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

test("ontology.retrieve_link_type", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.ontology.retrieveLinkType(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.delete_link_type", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.ontology.deleteLinkType(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.update_link_type", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","cardinality":"sample","created_at":"2023-12-31T23:59:59.999-05:30","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","source_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.ontology.updateLinkType(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateLinkTypeRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.list_object_types", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.ontology.listObjectTypes("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types",
  ]);
});

test("ontology.create_object_type", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.createObjectType(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateObjectTypeRequestSerializer.parse(
      parseJson('{"api_name":"sample","display_name":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types",
  ]);
});

test("ontology.retrieve_object_type", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"object_type":{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","display_name":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"},"properties":[{"api_name":"sample","created_at":"2023-12-31T23:59:59.999-05:30","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":true,"is_title":true,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
  });
  await client.ontology.retrieveObjectType(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.delete_object_type", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.ontology.deleteObjectType(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.update_object_type", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.updateObjectType(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateObjectTypeRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.list_object_type_instances", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"has_more":false,"instances":[{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}],"limit":-9007199254740993,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","offset":-9007199254740993}',
  });
  await client.ontology.listObjectTypeInstances(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances",
  ]);
});

test("ontology.retrieve_object_type_instance", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
  });
  await client.ontology.retrieveObjectTypeInstance(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "primary_key"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances/primary_key",
  ]);
});

test("ontology.retrieve_object_type_instance_link", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"has_more":false,"instances":[{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}],"limit":-9007199254740993,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","offset":-9007199254740993}',
  });
  await client.ontology.retrieveObjectTypeInstanceLink(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "primary_key",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances/primary_key/links/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.create_object_type_property", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":false,"is_title":true,"object_type_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.createObjectTypeProperty(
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

test("ontology.delete_property", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.ontology.deleteProperty(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.update_property", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","data_type":"sample","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_primary_key":false,"is_title":true,"object_type_id":"00000000-0000-0000-0000-000000000000","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.updateProperty(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdatePropertyDefinitionRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
