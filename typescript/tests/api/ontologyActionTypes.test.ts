// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateActionTypeRequestSerializer,
  UpdateActionTypeRequestSerializer,
  ExecuteActionRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("ontology.action_types.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.ontology.actionTypes.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types",
  ]);
});

test("ontology.action_types.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.actionTypes.create(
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

test("ontology.action_types.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.actionTypes.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.action_types.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.ontology.actionTypes.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.action_types.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"api_name":"sample","created_at":"2024-03-15T10:30:45.123+02:00","creator_id":"00000000-0000-0000-0000-000000000000","display_name":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","object_type_id":"00000000-0000-0000-0000-000000000000","operation":"sample","organization_id":"00000000-0000-0000-0000-000000000000","parameters":[{"api_name":"sample","data_type":"sample","display_name":"sample","property_api_name":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.ontology.actionTypes.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateActionTypeRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("ontology.action_types.execute", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"action_type_id":"00000000-0000-0000-0000-000000000000","executed":true,"message":"sample","operation":"sample"}',
  });
  await client.ontology.actionTypes.execute(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ExecuteActionRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/execute",
  ]);
});
