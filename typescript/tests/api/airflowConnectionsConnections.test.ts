// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateAirflowConnectionRequestSerializer,
  PatchAirflowConnectionRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("airflow_connections.connections.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"airflow_name":"sample","collision":true,"conditions":[{"status":"sample","type_":"sample"}],"conn_id":"sample","connection_type":"sample","connectivity_testable":false,"name":"sample","permission_level_applies":true,"phase":"sample","resolved_permission_level":"sample","spec_observed":false}]',
  });
  await client.airflowConnections.connections.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections",
  ]);
});

test("airflow_connections.connections.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"airflow_name":"sample","collision":true,"conditions":[{"status":"sample","type_":"sample"}],"conn_id":"sample","connection_type":"sample","connectivity_testable":false,"name":"sample","permission_level_applies":true,"phase":"sample","resolved_permission_level":"sample","spec_observed":false}',
  });
  await client.airflowConnections.connections.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateAirflowConnectionRequestSerializer.parse(parseJson('{"conn_id":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections",
  ]);
});

test("airflow_connections.connections.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"airflow_name":"sample","collision":true,"conditions":[{"status":"sample","type_":"sample"}],"conn_id":"sample","connection_type":"sample","connectivity_testable":false,"name":"sample","permission_level_applies":true,"phase":"sample","resolved_permission_level":"sample","spec_observed":false}',
  });
  await client.airflowConnections.connections.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "connection_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name",
  ]);
});

test("airflow_connections.connections.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.airflowConnections.connections.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "connection_name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name",
  ]);
});

test("airflow_connections.connections.update", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.airflowConnections.connections.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "connection_name",
    PatchAirflowConnectionRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name",
  ]);
});

test("airflow_connections.connections.create_airflow_s3_session", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"access_key_id":"sample","endpoint":"sample","region":"sample","secret_access_key":"sample","session_token":"sample"}',
  });
  await client.airflowConnections.connections.createAirflowS3Session(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "connection_name"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name/s3-session",
  ]);
});
