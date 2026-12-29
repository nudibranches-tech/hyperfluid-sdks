// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateStreamConnectorRequestSerializer,
  UpdateStreamConnectorRequestSerializer,
  StreamConnectorActionRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("stream_connectors.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":-2147483648,"state":"sample"}],"updated_at":"2024-03-15T10:30:45.123+02:00"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.streamConnectors.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors",
  ]);
});

test("stream_connectors.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":2147483647,"state":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.streamConnectors.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateStreamConnectorRequestSerializer.parse(
      parseJson(
        '{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors",
  ]);
});

test("stream_connectors.list_catalog", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"config_schema":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"default_tasks_max":123456789,"direction":"sink","display_name":"sample","external_endpoint":false,"kind":"sample","license":"sample","max_tasks_max":123456789,"plugin_version":"sample"}]',
  });
  await client.streamConnectors.listCatalog("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors/catalog",
  ]);
});

test("stream_connectors.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":2147483647,"state":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.streamConnectors.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("stream_connectors.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.streamConnectors.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("stream_connectors.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":2147483647,"state":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.streamConnectors.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateStreamConnectorRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("stream_connectors.create_action", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":2147483647,"state":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.streamConnectors.createAction(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    StreamConnectorActionRequestSerializer.parse(parseJson('{"action":"pause"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6/actions",
  ]);
});
